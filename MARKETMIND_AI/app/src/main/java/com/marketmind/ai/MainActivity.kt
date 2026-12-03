package com.marketmind.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import kotlin.math.max
import kotlin.math.min

private val Bg = Color(0xFF08111F)
private val Panel = Color(0xFF111E30)
private val Green = Color(0xFF36D6A0)
private val Red = Color(0xFFFF657A)
private val Muted = Color(0xFF91A1B7)
private val White = Color(0xFFF3F6FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MarketMindApp() }
    }
}

data class Stock(val symbol: String, val name: String, val price: Double, val change: Double, val signal: String, val risk: String, val entry: Double, val target: Double, val stop: Double)
private val sampleStocks = listOf(
    Stock("RELIANCE", "Reliance Industries", 1284.50, 0.84, "WATCH", "Medium", 1278.0, 1298.0, 1268.0),
    Stock("TCS", "Tata Consultancy Services", 3421.20, -0.62, "WAIT", "Low", 3410.0, 3450.0, 3388.0),
    Stock("HDFCBANK", "HDFC Bank", 1762.80, 1.12, "WATCH", "Medium", 1755.0, 1782.0, 1742.0),
    Stock("INFY", "Infosys", 1844.10, -1.05, "NO TRADE", "High", 1835.0, 1870.0, 1818.0),
    Stock("ICICIBANK", "ICICI Bank", 1298.60, 0.48, "WATCH", "Medium", 1292.0, 1312.0, 1282.0)
)

@Composable
fun MarketMindApp() {
    var tab by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf(sampleStocks.first()) }
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Green, background = Bg, surface = Panel,
        onBackground = White, onSurface = White
    )) {
        Scaffold(containerColor = Bg, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Market", "Scanner", "Calculator", "Learn").forEachIndexed { i, label ->
                    NavigationBarItem(selected = tab == i, onClick = { tab = i },
                        icon = { Icon(when(i) { 0 -> Icons.Default.ShowChart; 1 -> Icons.Default.Radar; 2 -> Icons.Default.Calculate; else -> Icons.Default.School }, null) },
                        label = { Text(label, fontSize = 11.sp) })
                }
            }
        }) { padding ->
            when(tab) {
                0 -> MarketScreen(padding, onSelect = { selected = it; tab = 1 })
                1 -> ScannerScreen(padding, selected)
                2 -> CalculatorScreen(padding)
                else -> LearnScreen(padding)
            }
        }
    }
}

@Composable
fun MarketScreen(padding: PaddingValues, onSelect: (Stock)->Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Spacer(Modifier.height(8.dp)); Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text("MARKETMIND", color = Green, fontSize = 12.sp, fontWeight = FontWeight.Bold); Text("Intraday trading desk", color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold) }
            Surface(color = Color(0xFF26394A), shape = RoundedCornerShape(50)) { Text("DEMO DATA", Modifier.padding(horizontal = 12.dp, vertical = 7.dp), color = Color(0xFFFFD27A), fontSize = 10.sp, fontWeight = FontWeight.Bold) }
        } }
        item { Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MarketIndexCard("NIFTY 50", "24,350.25", "+0.42%", true, Modifier.weight(1f))
            MarketIndexCard("SENSEX", "80,125.60", "+0.31%", true, Modifier.weight(1f))
        } }
        item { CardBlock {
            Text("TODAY'S MARKET BIAS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) { Text("NEUTRAL →", color = Color(0xFFFFD27A), fontSize = 23.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.weight(1f)); Text("Demo assessment", color = Muted, fontSize = 11.sp) }
            Text("Wait for price confirmation and volume expansion. Avoid chasing the first breakout.", color = White, fontSize = 13.sp)
        } }
        item { Row(verticalAlignment = Alignment.CenterVertically) { Text("Intraday watchlist", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.weight(1f)); Text("View all", color = Green, fontSize = 12.sp) } }
        items(sampleStocks.size) { idx ->
            val s = sampleStocks[idx]
            StockRow(s) { onSelect(s) }
        }
        item { DisclaimerCard() }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
fun MarketIndexCard(name: String, price: String, change: String, positive: Boolean, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(14.dp)) { Text(name, color = Muted, fontSize = 11.sp); Spacer(Modifier.height(7.dp)); Text(price, color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold); Text(change, color = if(positive) Green else Red, fontSize = 12.sp) }
    }
}

@Composable
fun CardBlock(content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) { Column(Modifier.padding(16.dp), content = content) }
}

@Composable
fun StockRow(stock: Stock, onClick: ()->Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text(stock.symbol, color = White, fontWeight = FontWeight.Bold); Text(stock.name, color = Muted, fontSize = 11.sp) }
            Column(horizontalAlignment = Alignment.End) { Text("₹${"%,.2f".format(stock.price)}", color = White, fontWeight = FontWeight.SemiBold); Text("${if(stock.change>=0) "+" else ""}${stock.change}%", color = if(stock.change>=0) Green else Red, fontSize = 12.sp) }
        }
    }
}

@Composable
fun ScannerScreen(padding: PaddingValues, selected: Stock) {
    var filter by remember { mutableStateOf("All") }
    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Spacer(Modifier.height(12.dp)); Text("AI opportunity scanner", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold); Text("Intraday setups · cash equity", color = Muted) }
        item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf("All","Watch","Wait","No trade").forEach { label -> FilterChip(selected = filter==label, onClick = { filter=label }, label={Text(label)}) } } }
        items(sampleStocks.filter { filter=="All" || it.signal.equals(filter, true) || (filter=="Watch" && it.signal=="WATCH") }.size) { idx ->
            val s = sampleStocks.filter { filter=="All" || it.signal.equals(filter, true) || (filter=="Watch" && it.signal=="WATCH") }[idx]
            CardBlock {
                Row(verticalAlignment = Alignment.CenterVertically) { Text(s.symbol, color = White, fontWeight = FontWeight.Bold); Spacer(Modifier.weight(1f)); SignalPill(s.signal) }
                Text(s.name, color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Metric("Entry zone", "₹${s.entry}"); Metric("Target", "₹${s.target}", Green); Metric("Stop-loss", "₹${s.stop}", Red) }
                Spacer(Modifier.height(10.dp))
                Text("Risk: ${s.risk} · Demo setup only. Confirm with current data, liquidity and price action.", color = Muted, fontSize = 11.sp)
            }
        }
        item { Text("Selected watchlist item: ${selected.symbol}", color = Muted, fontSize = 11.sp) }
        item { DisclaimerCard() }
    }
}

@Composable
fun SignalPill(signal: String) {
    val c = when(signal) { "WATCH" -> Color(0xFFB7E9D7); "WAIT" -> Color(0xFFFFD27A); else -> Color(0xFFFFA6B2) }
    Surface(color = c.copy(alpha=.14f), shape = RoundedCornerShape(50)) { Text(signal, Modifier.padding(horizontal=10.dp, vertical=5.dp), color=c, fontSize=10.sp, fontWeight=FontWeight.Bold) }
}
@Composable fun Metric(label:String, value:String, color:Color=White) { Column { Text(label, color=Muted, fontSize=10.sp); Text(value, color=color, fontSize=13.sp, fontWeight=FontWeight.Bold) } }

@Composable
fun CalculatorScreen(padding: PaddingValues) {
    var capital by remember { mutableStateOf("5000") }
    var entry by remember { mutableStateOf("250") }
    var stop by remember { mutableStateOf("245") }
    var risk by remember { mutableFloatStateOf(1f) }
    val c = capital.toDoubleOrNull() ?: 0.0
    val e = entry.toDoubleOrNull() ?: 0.0
    val s = stop.toDoubleOrNull() ?: 0.0
    val riskBudget = c * risk / 100.0
    val byCapital = if(e>0) (c/e).toInt() else 0
    val byRisk = if(e>s && e>0) (riskBudget/(e-s)).toInt() else 0
    val qty = min(byCapital, byRisk)
    val used = qty * e
    val loss = qty * max(0.0, e-s)
    Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Position calculator", color=White, fontSize=24.sp, fontWeight=FontWeight.Bold)
        Text("Size an intraday cash-equity trade by capital and risk.", color=Muted)
        CardBlock {
            NumberField("Available capital (₹)", capital) { capital=it }
            NumberField("Entry price (₹)", entry) { entry=it }
            NumberField("Stop-loss price (₹)", stop) { stop=it }
            Text("Risk per trade: ${"%.1f".format(risk)}%", color=White)
            Slider(value=risk, onValueChange={risk=it}, valueRange=.5f..3f)
        }
        CardBlock {
            Text("CALCULATED POSITION", color=Green, fontSize=11.sp, fontWeight=FontWeight.Bold)
            BigResult("Shares", qty.toString())
            BigResult("Capital used", "₹${"%.2f".format(used)}")
            BigResult("Estimated stop-loss risk", "₹${"%.2f".format(loss)}", Red)
            BigResult("Risk budget", "₹${"%.2f".format(riskBudget)}")
            Text(if(e<=s || e<=0) "Enter a valid entry price above the stop-loss." else if(qty==0) "No position fits both your capital and risk limits." else "Quantity is limited by the smaller of capital capacity and risk capacity.", color=Muted, fontSize=11.sp)
        }
        DisclaimerCard()
    }
}
@Composable fun NumberField(label:String, value:String, onValue:(String)->Unit) { OutlinedTextField(value=value, onValueChange=onValue, label={Text(label)}, modifier=Modifier.fillMaxWidth(), singleLine=true) }
@Composable fun BigResult(label:String, value:String, color:Color=White) { Row(Modifier.fillMaxWidth().padding(vertical=5.dp), horizontalArrangement=Arrangement.SpaceBetween) { Text(label,color=Muted); Text(value,color=color,fontWeight=FontWeight.Bold) } }

@Composable
fun LearnScreen(padding: PaddingValues) {
    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(18.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        item { Text("Intraday playbook", color=White, fontSize=24.sp, fontWeight=FontWeight.Bold); Text("A disciplined checklist before every trade.", color=Muted) }
        item { LearnCard("1. Market context", "Check NIFTY, BANK NIFTY, sector strength and major scheduled events before looking for a setup.") }
        item { LearnCard("2. Liquidity first", "Prefer liquid stocks with healthy traded value and tight spreads. Avoid thinly traded names.") }
        item { LearnCard("3. Wait for confirmation", "A breakout should be supported by volume and a defined invalidation level. Avoid chasing extended candles.") }
        item { LearnCard("4. Define risk first", "Set a stop-loss before entry. Size the position from the rupee risk budget, not from excitement.") }
        item { LearnCard("5. Respect the clock", "Intraday positions must be closed before the market session ends. Check broker/exchange square-off rules.") }
        item { LearnCard("6. Review every trade", "Record setup, entry, exit, slippage and reason. Evaluate performance over a meaningful sample.") }
        item { DisclaimerCard() }
    }
}
@Composable fun LearnCard(title:String, body:String) { CardBlock { Text(title,color=Green,fontWeight=FontWeight.Bold); Text(body,color=White,fontSize=13.sp) } }
@Composable fun DisclaimerCard() { CardBlock { Text("IMPORTANT · DEMO BUILD", color=Color(0xFFFFD27A), fontWeight=FontWeight.Bold, fontSize=11.sp); Text("All displayed market prices and signals are illustrative sample data, not live NSE/BSE quotes or real predictions. This starter build does not connect to a broker or place orders. Verify live data, exchange permissions and charges before using real money. Intraday trading can result in rapid losses.", color=Muted, fontSize=11.sp) } }

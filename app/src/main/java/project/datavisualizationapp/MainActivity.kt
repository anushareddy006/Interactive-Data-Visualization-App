package project.datavisualizationapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.*
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.ValueFormatter
import com.github.mikephil.charting.utils.ColorTemplate
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var lineChart: LineChart
    private lateinit var barChart: BarChart
    private lateinit var pieChart: PieChart
    private lateinit var chartSpinner: Spinner
    private lateinit var btnRefresh: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lineChart = findViewById(R.id.lineChart)
        barChart = findViewById(R.id.barChart)
        pieChart = findViewById(R.id.pieChart)
        chartSpinner = findViewById(R.id.chartSpinner)
        btnRefresh = findViewById(R.id.btnRefresh)

        chartSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("Line Chart", "Bar Chart", "Pie Chart")
        )

        btnRefresh.setOnClickListener {
            loadData()
        }

        loadData()
    }

    private fun loadData() {
        val data = listOf(
            DataPoint("Jan", 100f),
            DataPoint("Feb", 200f),
            DataPoint("Mar", 150f),
            DataPoint("Apr", 300f),
            DataPoint("May", 250f)
        )

        updateChart(data)
    }

    private fun updateChart(data: List<DataPoint>) {
        lineChart.visibility = View.GONE
        barChart.visibility = View.GONE
        pieChart.visibility = View.GONE

        when (chartSpinner.selectedItem.toString()) {
            "Line Chart" -> showLineChart(data)
            "Bar Chart" -> showBarChart(data)
            "Pie Chart" -> showPieChart(data)
        }
    }

    private fun showLineChart(data: List<DataPoint>) {
        lineChart.visibility = View.VISIBLE

        val entries = data.mapIndexed { i, d -> Entry(i.toFloat(), d.value) }
        val dataSet = LineDataSet(entries, "Sales")

        dataSet.color = Color.BLUE
        dataSet.setCircleColor(Color.BLUE)

        lineChart.data = LineData(dataSet)
        configureXAxis(lineChart.xAxis, data)
        lineChart.invalidate()
    }

    private fun showBarChart(data: List<DataPoint>) {
        barChart.visibility = View.VISIBLE

        val entries = data.mapIndexed { i, d -> BarEntry(i.toFloat(), d.value) }
        val dataSet = BarDataSet(entries, "Sales")

        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()

        barChart.data = BarData(dataSet)
        configureXAxis(barChart.xAxis, data)
        barChart.invalidate()
    }

    private fun showPieChart(data: List<DataPoint>) {
        pieChart.visibility = View.VISIBLE

        val entries = data.map { PieEntry(it.value, it.label) }
        val dataSet = PieDataSet(entries, "Sales")

        dataSet.colors = ColorTemplate.COLORFUL_COLORS.toList()

        pieChart.data = PieData(dataSet)
        pieChart.invalidate()
    }

    private fun configureXAxis(xAxis: XAxis, data: List<DataPoint>) {
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.valueFormatter = object : ValueFormatter() {
            override fun getFormattedValue(value: Float): String {
                return data.getOrNull(value.toInt())?.label ?: ""
            }
        }
    }
}

data class DataPoint(val label: String, val value: Float)
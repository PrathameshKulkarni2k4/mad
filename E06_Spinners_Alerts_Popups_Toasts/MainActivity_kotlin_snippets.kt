// Spinner
val adapter = ArrayAdapter.createFromResource(this,
    R.array.planets_array, android.R.layout.simple_spinner_item)
adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
spinner.adapter = adapter
spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
    override fun onItemSelected(p: AdapterView<*>, v: View?, pos: Int, id: Long) {
        tvSelected.text = "Selected: ${p.getItemAtPosition(pos)}"
    }
    override fun onNothingSelected(p: AdapterView<*>) {}
}
// AlertDialog
btnAlert.setOnClickListener {
    AlertDialog.Builder(this)
        .setTitle("Confirm").setMessage("Are you sure?")
        .setPositiveButton("Yes") { _, _ -> Toast.makeText(this,"Yes",Toast.LENGTH_SHORT).show() }
        .setNegativeButton("No", null).show()
}

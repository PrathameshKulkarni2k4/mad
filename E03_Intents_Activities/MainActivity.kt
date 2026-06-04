btnExplicit.setOnClickListener {
    val intent = Intent(this, SecondActivity::class.java)
    intent.putExtra("MESSAGE_KEY", etMessage.text.toString())
    startActivity(intent)
}
btnImplicit.setOnClickListener {
    val intent = Intent(Intent.ACTION_VIEW,
        Uri.parse("https://www.google.com"))
    startActivity(intent)
}

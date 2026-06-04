override fun onCreateOptionsMenu(menu: Menu): Boolean {
    menuInflater.inflate(R.menu.options_menu, menu)
    return true
}
override fun onOptionsItemSelected(item: MenuItem): Boolean {
    tvResult.text = "Options: ${item.title}"
    return true
}
override fun onCreateContextMenu(menu: ContextMenu, v: View,
    menuInfo: ContextMenu.ContextMenuInfo?) {
    super.onCreateContextMenu(menu, v, menuInfo)
    menuInflater.inflate(R.menu.context_menu, menu)
}
override fun onContextItemSelected(item: MenuItem): Boolean {
    tvResult.text = "Context: ${item.title}"
    return true
}

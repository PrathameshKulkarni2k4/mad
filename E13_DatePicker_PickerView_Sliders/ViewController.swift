import UIKit
 
// ⚠ IMPORTANT: Add UIPickerViewDataSource, UIPickerViewDelegate to the class
class ViewController: UIViewController,
                       UIPickerViewDataSource,
                       UIPickerViewDelegate {
 
    // ── Outlets ─────────────────────────────────────────────
    @IBOutlet weak var datePicker:         UIDatePicker!
    @IBOutlet weak var dateLabel:          UILabel!
 
    @IBOutlet weak var itemPicker:         UIPickerView!
    @IBOutlet weak var selectedItemLabel:  UILabel!
 
    @IBOutlet weak var slider:             UISlider!
    @IBOutlet weak var sliderValueLabel:   UILabel!
 
    // ── Data for UIPickerView ────────────────────────────────
    let colorItems = ["Red", "Green", "Blue", "Yellow", "Purple", "Orange"]
 
    // ── viewDidLoad ──────────────────────────────────────────
    override func viewDidLoad() {
        super.viewDidLoad()
 
        // Connect this ViewController as the data source and delegate
        // for the UIPickerView — VERY IMPORTANT
        itemPicker.dataSource = self
        itemPicker.delegate   = self
 
        // Set initial values
        sliderValueLabel.text  = "50"
        selectedItemLabel.text = "Selected: " + colorItems[0]
 
        // Show today's date on load
        updateDateLabel(date: datePicker.date)
    }
 
    // ════════════════════════════════════════════════════════
    // UIPickerViewDataSource Protocol Methods
    // ════════════════════════════════════════════════════════
 
    // How many columns (we only need 1)
    func numberOfComponents(in pickerView: UIPickerView) -> Int {
        return 1
    }
 
    // How many rows in the single column
    func pickerView(_ pickerView: UIPickerView,
                    numberOfRowsInComponent component: Int) -> Int {
        return colorItems.count
    }
 
    // ════════════════════════════════════════════════════════
    // UIPickerViewDelegate Protocol Methods
    // ════════════════════════════════════════════════════════
 
    // What text to show for each row
    func pickerView(_ pickerView: UIPickerView,
                    titleForRow row: Int,
                    forComponent component: Int) -> String? {
        return colorItems[row]
    }
 
    // Called when user scrolls to a new row
    func pickerView(_ pickerView: UIPickerView,
                    didSelectRow row: Int,
                    inComponent component: Int) {
        selectedItemLabel.text = "Selected: " + colorItems[row]
    }
 
    // ════════════════════════════════════════════════════════
    // @IBAction: DatePicker — triggered on Value Changed event
    // ════════════════════════════════════════════════════════
    @IBAction func dateChanged(_ sender: UIDatePicker) {
        updateDateLabel(date: sender.date)
    }
 
    // Helper: format a Date and set dateLabel
    private func updateDateLabel(date: Date) {
        let formatter       = DateFormatter()
        formatter.dateStyle = .long    // e.g. June 1, 2026
        formatter.timeStyle = .none
        dateLabel.text      = "Date: " + formatter.string(from: date)
    }
 
    // ════════════════════════════════════════════════════════
    // @IBAction: Slider — triggered on Value Changed event
    // ════════════════════════════════════════════════════════
    @IBAction func sliderChanged(_ sender: UISlider) {
        // sender.value is a Float — convert to Int for clean display
        let intValue        = Int(sender.value)
        sliderValueLabel.text = "\(intValue)"
    }
}

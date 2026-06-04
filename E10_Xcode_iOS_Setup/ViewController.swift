import UIKit
 
class ViewController: UIViewController {
 
    // ── @IBOutlet: connects to UILabel in storyboard ──────
    // 'weak' means it doesn't prevent memory from being freed
    // '!' means it is implicitly unwrapped (will exist when used)
    @IBOutlet weak var messageLabel: UILabel!
 
    // ── viewDidLoad: called once when screen loads ─────────
    override func viewDidLoad() {
        super.viewDidLoad()  // always call super first
 
        // Set initial label text
        messageLabel.text = "Welcome!"
        messageLabel.textColor = UIColor.systemBlue
        messageLabel.font = UIFont.boldSystemFont(ofSize: 24)
    }
 
    // ── @IBAction: called when button is tapped ────────────
    // sender is the UIButton that was tapped
    @IBAction func buttonTapped(_ sender: UIButton) {
        messageLabel.text = "Hello from Xcode!"
        messageLabel.textColor = UIColor.systemGreen
 
        // Change button title after first tap
        sender.setTitle("Clicked!", for: .normal)
        sender.isEnabled = false  // disable button after click
    }
}

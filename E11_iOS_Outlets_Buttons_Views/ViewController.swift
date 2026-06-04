import UIKit
 
class ViewController: UIViewController {
 
    // ── Outlets: connect these to storyboard via Ctrl-drag ─
    @IBOutlet weak var myLabel:     UILabel!
    @IBOutlet weak var myView:      UIView!
    @IBOutlet weak var myImageView: UIImageView!
 
    override func viewDidLoad() {
        super.viewDidLoad()
 
        // ── Initial setup for UILabel ──────────────────────
        myLabel.text          = "Initial Text"
        myLabel.textColor     = UIColor.darkGray
        myLabel.font          = UIFont.systemFont(ofSize: 20)
        myLabel.textAlignment = .center
 
        // ── Initial setup for UIView ───────────────────────
        myView.backgroundColor    = UIColor.lightGray
        myView.layer.cornerRadius = 12   // rounded corners
        myView.layer.borderWidth  = 1
        myView.layer.borderColor  = UIColor.gray.cgColor
 
        // ── Initial setup for UIImageView ──────────────────
        myImageView.image           = UIImage(named: "image1")
        myImageView.contentMode     = .scaleAspectFit
        myImageView.layer.cornerRadius = 10
        myImageView.clipsToBounds   = true  // needed for cornerRadius to work
    }
 
    // ── Action: triggered when button is tapped ────────────
    @IBAction func buttonTapped(_ sender: UIButton) {
 
        // Change UILabel
        myLabel.text      = "Button Tapped!"
        myLabel.textColor = UIColor.systemGreen
 
        // Change UIView background color
        myView.backgroundColor = UIColor.systemBlue
 
        // Change UIImageView image
        myImageView.image = UIImage(named: "image2")
 
        // Add a subtle animation
        UIView.animate(withDuration: 0.3) {
            self.myView.transform = CGAffineTransform(scaleX: 1.1, y: 1.1)
        } completion: { _ in
            UIView.animate(withDuration: 0.2) {
                self.myView.transform = .identity
            }
        }
 
        // Disable button to prevent multiple taps
        sender.setTitle("Tapped!", for: .normal)
        sender.isEnabled = false
        sender.backgroundColor = UIColor.systemGray
    }
}

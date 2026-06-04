import UIKit
 
// ── MODEL: Data structure for a user profile ──────────────
// struct is a value type — perfect for simple data models
struct UserProfile {
    let name:      String
    let age:       Int
    let course:    String
    let imageName: String
}
 
// ── CONTROLLER: Manages the View and Data ──────────────────
class ViewController: UIViewController {
 
    // ── OUTLETS: Connections to UI elements in storyboard ──
    @IBOutlet weak var profileImageView: UIImageView!
    @IBOutlet weak var nameLabel:        UILabel!
    @IBOutlet weak var ageLabel:         UILabel!
 
    override func viewDidLoad() {
        super.viewDidLoad()
 
        // ── Style the profile image ────────────────────────
        profileImageView.layer.cornerRadius = 50  // half of 100 = circle
        profileImageView.clipsToBounds       = true
        profileImageView.layer.borderWidth   = 3
        profileImageView.layer.borderColor   = UIColor.systemBlue.cgColor
        profileImageView.contentMode         = .scaleAspectFill
 
        // ── Style the labels ───────────────────────────────
        nameLabel.font          = UIFont.boldSystemFont(ofSize: 22)
        nameLabel.textColor     = UIColor.label
        nameLabel.textAlignment = .center
 
        ageLabel.font           = UIFont.systemFont(ofSize: 16)
        ageLabel.textColor      = UIColor.secondaryLabel
        ageLabel.textAlignment  = .center
 
        // ── MODEL: Create sample user data ─────────────────
        let user = UserProfile(
            name:      "Shrenik Patil",
            age:       21,
            course:    "B.Tech CSE",
            imageName: "profilePic"
        )
 
        // ── VIEW: Assign model data to UI elements ──────────
        nameLabel.text        = "👤 \(user.name)"
        ageLabel.text         = "🎓 \(user.course)  |  Age: \(user.age)"
        profileImageView.image = UIImage(named: user.imageName)
    }
}

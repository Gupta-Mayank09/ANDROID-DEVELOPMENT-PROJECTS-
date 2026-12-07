package com.example.quizapp

object QuizData {
    fun categories() = listOf("General Knowledge", "Science", "Technology")

    fun questions(category: String): List<Question> = when (category) {
        "Science" -> listOf(
            q("Which planet is known as the Red Planet?", "Earth", "Mars", "Jupiter", "Venus", 1),
            q("What gas do plants absorb from the atmosphere?", "Oxygen", "Nitrogen", "Carbon dioxide", "Hydrogen", 2),
            q("What is the chemical symbol for water?", "CO2", "H2O", "O2", "NaCl", 1),
            q("Which part of the cell contains genetic material?", "Nucleus", "Ribosome", "Cell wall", "Cytoplasm", 0),
            q("What force keeps planets in orbit around the Sun?", "Friction", "Magnetism", "Gravity", "Electricity", 2),
            q("What is the closest star to Earth?", "Sirius", "The Sun", "Polaris", "Alpha Centauri", 1),
            q("Which organ pumps blood around the body?", "Lungs", "Brain", "Liver", "Heart", 3),
            q("At sea level, water boils at what temperature?", "50°C", "100°C", "150°C", "200°C", 1),
            q("Which vitamin is produced when skin is exposed to sunlight?", "Vitamin A", "Vitamin B12", "Vitamin C", "Vitamin D", 3),
            q("What is the hardest naturally occurring substance?", "Iron", "Quartz", "Diamond", "Granite", 2)
        )
        "Technology" -> listOf(
            q("What does CPU stand for?", "Central Processing Unit", "Computer Personal Unit", "Core Program Utility", "Central Power User", 0),
            q("Which language is commonly used for Android development?", "Kotlin", "Swift", "Ruby", "PHP", 0),
            q("What does HTML stand for?", "Hyper Trainer Marking Language", "HyperText Markup Language", "HighText Machine Language", "Hyperlink Text Management Language", 1),
            q("Which device is used to connect networks?", "Monitor", "Router", "Keyboard", "Scanner", 1),
            q("What does RAM provide to a computer?", "Permanent storage", "Temporary working memory", "Internet access", "Power supply", 1),
            q("Which of these is an operating system?", "Python", "Linux", "HTML", "Wi-Fi", 1),
            q("What does URL identify?", "A web resource address", "A processor type", "A storage format", "A programming loop", 0),
            q("Which technology is used for wireless local networking?", "HDMI", "USB", "Wi-Fi", "SATA", 2),
            q("What is the main purpose of a database?", "Edit images", "Organize and store data", "Cool a processor", "Create animations", 1),
            q("Which number system do computers use internally?", "Decimal", "Binary", "Roman", "Octal only", 1)
        )
        else -> listOf(
            q("What is the capital of India?", "Mumbai", "New Delhi", "Kolkata", "Chennai", 1),
            q("Who wrote the national anthem of India?", "Bankim Chandra", "Rabindranath Tagore", "Sarojini Naidu", "Premchand", 1),
            q("Which is the largest ocean on Earth?", "Atlantic", "Indian", "Pacific", "Arctic", 2),
            q("How many continents are there?", "Five", "Six", "Seven", "Eight", 2),
            q("Which is the currency of Japan?", "Won", "Yen", "Yuan", "Ringgit", 1),
            q("Who was the first person to walk on the Moon?", "Yuri Gagarin", "Neil Armstrong", "Buzz Aldrin", "Michael Collins", 1),
            q("Which is the largest planet in our solar system?", "Earth", "Saturn", "Jupiter", "Neptune", 2),
            q("In which city is the Taj Mahal located?", "Jaipur", "Agra", "Delhi", "Lucknow", 1),
            q("How many days are there in a leap year?", "365", "366", "364", "367", 1),
            q("Which animal is known as the Ship of the Desert?", "Horse", "Elephant", "Camel", "Donkey", 2)
        )
    }

    private fun q(text: String, a: String, b: String, c: String, d: String, correct: Int) =
        Question(text, listOf(a, b, c, d), correct, "Correct answer: ${listOf(a, b, c, d)[correct]}")
}

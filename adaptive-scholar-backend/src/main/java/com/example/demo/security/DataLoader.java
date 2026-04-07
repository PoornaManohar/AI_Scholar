package com.example.demo.security;

import com.example.demo.model.Course;
import com.example.demo.model.Lesson;
import com.example.demo.model.Question;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public void run(String... args) throws Exception {
        courseRepository.deleteAll();
        System.out.println("Cleared old curriculum...");

        // 1. Re-seed MERN Course
        Course mernCourse = new Course();
        mernCourse.setTitle("Complete MERN Stack Development");
        mernCourse.setDescription("Master MongoDB, Express, React, and Node.js with real-world projects based on the ultimate curriculum.");
        mernCourse.setImage("https://images.unsplash.com/photo-1633356122544-f134324a6cee?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80");
        mernCourse.setProgress(64);
        mernCourse.setModulesCount(14);
        
        String[][] mernVideos = {
            {"H-9l-gTq-C4", "MERN Stack Project | Fullstack Tutorial", "01: Core API & MongoDB"},
            {"JR9BeI7FY3M", "Middleware in a MERN Stack Project | REST API Tutorial", "01: Core API & MongoDB"},
            {"cUV3uYXEOxI", "MongoDB MERN Stack Tutorial | MERN Project Data", "01: Core API & MongoDB"},
            {"Iw_LHrip-iw", "MERN API Controllers & Routers | MERN Stack Project", "01: Core API & MongoDB"},
            {"5cc09qZK0VU", "React.js App Project | MERN Stack Tutorial", "02: React Frontend & RTK"},
            {"TPAAQnVxc-I", "MERN Stack Project with React Redux and RTK Query", "02: React Frontend & RTK"},
            {"H3Vo2NJgPvQ", "React Forms with Redux & RTK Query | MERN Stack Tutorial", "02: React Frontend & RTK"},
            {"4TtAGhr61VI", "MERN Stack Authentication with JWT Access, Refresh Tokens, Cookies", "03: Authentication & JWT"},
            {"PDJm1Hwx0oo", "Login Authentication in React.js with Redux | MERN Stack Project", "03: Authentication & JWT"},
            {"9YnZHQsWmJs", "JWT Authentication | Persist Login State on Refresh | MERN Stack", "03: Authentication & JWT"},
            {"UhrmPH3TLus", "User Role-Based Access Control & Permissions in React JS | MERN Stack", "04: Advanced & Deployment"},
            {"jEVyPJ3U_y0", "Code Refactoring in React, Node.js, Express, MongoDB | MERN Stack Project", "04: Advanced & Deployment"},
            {"l134cBAJCuc", "Deploy a Full Stack App - React, Node.js, Express, Mongo | MERN Tutorial", "04: Advanced & Deployment"},
            {"CvCiNeLnZ00", "MERN Stack Full Tutorial & Project | Complete All-in-One Course | 8 Hours", "04: Advanced & Deployment"}
        };

        List<Lesson> mernLessons = new ArrayList<>();
        for (String[] v : mernVideos) {
            Lesson l = new Lesson();
            l.setVideoUrl(v[0]);
            l.setTitle(v[1]);
            l.setModule(v[2]);
            l.setDescription("Learn: " + v[1]);
            l.setDuration("45:00");
            l.setCourse(mernCourse);
            mernLessons.add(l);
        }
        mernCourse.setLessons(mernLessons);
        courseRepository.save(mernCourse);

        // 2. Seed Next-Gen AI Course
        Course aiCourse = new Course();
        aiCourse.setTitle("Next-Gen AI: Mastering DeepSeek, LLMs, and Generative Tools");
        aiCourse.setDescription("Comprehensive journey from basic AI concepts to advanced Deep Learning, LLMs, and DeepSeek tools.");
        aiCourse.setImage("https://images.unsplash.com/photo-1677442136019-21780ecad995?auto=format&fit=crop&q=80&w=800"); 
        aiCourse.setProgress(12);
        aiCourse.setModulesCount(60);

        String[][] aiVideos = {
            {"4jmsHaJ7xEA", "Artificial Intelligence | What is AI | Introduction to Artificial Intelligence", "01: AI Fundamentals"},
            {"JMUxmLyrhSk", "Artificial Intelligence Full Course | Artificial Intelligence Tutorial for Beginners", "01: AI Fundamentals"},
            {"UFDOY1wOOz0", "Artificial Intelligence in 2 Minutes | What is Artificial Intelligence?", "01: AI Fundamentals"},
            {"5hNK7-N23eU", "Introduction to Artificial Intelligence | Deep Learning", "01: AI Fundamentals"},
            {"0vfZFL-ftz0", "What is Artificial Intelligence | Artificial Intelligence Tutorial For Beginners", "01: AI Fundamentals"},
            {"Y46zXHvUB1s", "Top 10 Applications Of Artificial Intelligence in 2021", "01: AI Fundamentals"},
            {"WZVAfLreIwM", "Artificial Intelligence Tutorial for Beginners | Artificial Intelligence Explained", "01: AI Fundamentals"},
            {"DhdUlDIAG7Y", "Q Learning Explained | Reinforcement Learning Using Python | Q Learning in AI", "02: Machine Learning"},
            {"oV74Najm6Nc", "What Is Artificial Intelligence? | Artificial Intelligence (AI) In 10 Minutes", "02: Machine Learning"},
            {"Pj0neYUp9Tc", "What is Machine Learning? | Machine Learning Basics | Machine Learning Tutorial", "02: Machine Learning"},
            {"PbCl67GY1ck", "Breadth First Search Algorithm In 10 Minutes | BFS in Artificial Intelligence", "02: Machine Learning"},
            {"masnR4-vt3M", "Top 10 Benefits Of Artificial Intelligence in 2021 | Artificial Intelligence Advantages", "02: Machine Learning"},
            {"dafuAz_CV7Q", "What is Deep Learning | Deep Learning Simplified | Deep Learning Tutorial", "03: Deep Learning"},
            {"WSbgixdC9g8", "AI vs Machine Learning vs Deep Learning | AI vs ML vs DL - Differences Explained", "03: Deep Learning"},
            {"nl_4WFHQ4LU", "Deep Learning Tutorial | Deep Learning Tutorial for Beginners | Neural Networks", "03: Deep Learning"},
            {"yX8KuPZCAMo", "TensorFlow Tutorial | Deep Learning Using TensorFlow | TensorFlow Tutorial Python", "03: Deep Learning"},
            {"fv6Qll3laUU", "Artificial Neural Network Tutorial | Deep Learning With Neural Networks", "04: Neural Networks"},
            {"y7qrilE-Zlc", "Recurrent Neural Networks (RNN) | RNN LSTM | Deep Learning Tutorial | Tensorflow Tutorial", "04: Neural Networks"},
            {"umGJ30-15_A", "Convolutional Neural Network (CNN) | Convolutional Neural Networks With TensorFlow", "04: Neural Networks"},
            {"VpUKOLtqBSA", "Deep Learning Using TensorFlow | Deep Learning with Tensorflow Certification Training", "04: Neural Networks"},
            {"uh2Fh6df7Lg", "TensorFlow Explained | Deep Learning Using TensorFlow | TensorFlow Tutorial", "05: Advanced Tooling"},
            {"wh7_etX91ls", "TensorFlow Object Detection | Realtime Object Detection with TensorFlow", "05: Advanced Tooling"},
            {"XNKeayZW4dY", "Keras Tutorial For Beginners | Creating Deep Learning Models Using Keras In Python", "05: Advanced Tooling"},
            {"y5swZ2Q_lBw", "Types Of Artificial Intelligence | Artificial Intelligence Explained | What is AI?", "05: Advanced Tooling"},
            {"7O60HOZRLng", "Artificial Intelligence with Python | Artificial Intelligence Tutorial using Python", "06: AI in Practice"},
            {"V-O-RFSRe-E", "Knowledge Representation in AI | Semantic Networks | Artificial Intelligence Tutorial", "06: AI in Practice"},
            {"_ThdIOA9Lbk", "Hill Climbing Algorithm | Hill Climbing in Artificial Intelligence | Data Science Tutorial", "06: AI in Practice"},
            {"amlkE0g-YFU", "A* Algorithm in AI | A Star Search Algorithm | Artificial Intelligence Tutorial", "06: AI in Practice"},
            {"K_Mh21P9OwA", "Top 10 Artificial Intelligence Technologies in 2020 | Artificial Intelligence Trends", "06: AI in Practice"},
            {"XCI5j_oEWmQ", "The Future of AI | How will Artificial Intelligence Change the World in 2020?", "07: The Future Landscape"},
            {"Zsl7ttA9Kcg", "What is Cognitive AI? Cognitive Computing vs Artificial Intelligence | AI Tutorial", "07: The Future Landscape"},
            {"JFB_751d2uc", "Future of AI/ML | Rise Of Artificial Intelligence & Machine Learning", "07: The Future Landscape"},
            {"Y2vMNCNM4_c", "AI in Space Science | Future of Artificial Intelligence | Artificial Intelligence Training", "07: The Future Landscape"},
            {"-NTzW2Jvris", "How to become an Artificial Intelligence Engineer | AI Engineer Skills | Python Tutorial", "08: AI Careers"},
            {"bZwpXEgG0to", "AI Roadmap For 2021 | Learn AI | Artificial Intelligence Careers | Data Science Training", "08: AI Careers"},
            {"FgzDw23vPDg", "AI Roadmap For 2021 | Learn AI | Artificial Intelligence Careers | Edureka Rewind", "08: AI Careers"},
            {"oB1-27Qk4sU", "Artificial Intelligence Tutorial for beginners | Edureka | Deep Learning Rewind - 3", "08: AI Careers"},
            {"aESz_y6U_x4", "Recurrent Neural Networks Tutorial | Tensorflow Tutorial | Edureka | Deep Learning Rewind - 4", "08: AI Careers"},
            {"GxhZs9X0YK8", "The Future of AI | How will Artificial Intelligence Change the World in 2020? | Edureka Rewind", "09: Review Seminars"},
            {"spnQq0HXZVc", "How AI is changing the Gaming Industry in 2021 | Artificial Intelligence Training", "09: Review Seminars"},
            {"XXr5RnWzskA", "AI vs ML vs Deep Learning | Difference between AI, ML and DL | AI-ML Training", "09: Review Seminars"},
            {"cvCG5SdInZE", "How to become an AI Engineer | Artificial Intelligence Roadmap | AI Career Path", "09: Review Seminars"},
            {"7V_AebZFlpo", "Artificial Intelligence Project Ideas | Artificial Intelligence Training", "09: Review Seminars"},
            {"KvgCq9KsnAE", "Dangers of AI | How Dangerous is Artificial Intelligence | Learn AI", "10: Modern Concepts"},
            {"3M1wUK2zCKY", "Hierarchical Clustering | Agglomerative and Divisive Hierarchical Clustering Explained", "10: Modern Concepts"},
            {"egOUSobY6N4", "Water Jug Problem in Artificial Intelligence | State Representation & Solution", "10: Modern Concepts"},
            {"eciABhWBiUc", "Feature selection in Machine Learning | Feature Selection Techniques with Examples", "10: Modern Concepts"},
            {"VOaoabf3LPM", "Artificial Intelligence Full Course in 10 Hours [2024] | Artificial Intelligence Tutorial", "10: Modern Concepts"},
            {"gMa_QHSAxOY", "Top 10 Generative AI Tools | Generative AI Tools | AI Edureka", "11: Generative AI"},
            {"r9F-SjS5Ec0", "Hands-on Rust | Rust Tutorial | Rust Programming Language | Edureka", "11: Generative AI"},
            {"_JzMe6ijR0A", "Firebase Firestore Tutorial | Basics of Firestore | Edureka", "11: Generative AI"},
            {"7HfRNqRCkBc", "Artificial Intelligence Full Course in 10 Hours [2024] | Artificial Intelligence Tutorial", "11: Generative AI"},
            {"THtGV_9lc68", "Artificial Intelligence Full Course - 10 Hours | Artificial Intelligence Tutorial [2024]", "11: Generative AI"},
            {"dBvdGJVF4ic", "Midjourney AI Tutorial | Learn How To Use Midjourney AI Under 10 Minutes", "11: Generative AI"},
            {"lAkjqDk4J4k", "AI Tutorial for Beginners | Artificial Intelligence (AI) for Beginners | AI Explained", "12: DeepSeek & Ethics"},
            {"vck4kXGV63o", "AI for Business | How AI Could Empower Businesses | AI for Business Leaders", "12: DeepSeek & Ethics"},
            {"COgvUFGLPCs", "What Is AI Ethics | AI Ethics Foundation | How to Implement AI Ethics", "12: DeepSeek & Ethics"},
            {"e2_ftgGLTss", "AI and Industry 4.0 | Industry 4.0 with Artificial Intelligence | What is Industry 4.0", "12: DeepSeek & Ethics"},
            {"HA4G14DCiT0", "AI for Marketing |Top AI Marketing Tools | Beginner's Guide to AI Marketing", "12: DeepSeek & Ethics"},
            {"FeNv9mQe8Vk", "Artificial Intelligence Full Course - 10 Hours | Artificial Intelligence Tutorial", "12: DeepSeek & Ethics"},
            {"88rBTI75wYA", "DeepSeek vs OpenAI: Who Wins the AI Race? | DeepSeek R1 vs ChatGPT o1", "13: Mastery 2026"},
            {"tNY31oAgELg", "Top 5 AI Frameworks in 2025 | AI Frameworks to Learn in 2026 | Edureka", "13: Mastery 2026"},
            {"WJM1NeCl2Aw", "Top 15 AI Skills You Need to Know in 2026 | 15 AI Skills You NEED NOW", "13: Mastery 2026"},
            {"TSErdn-wBSI", "AI Engineer Learning Path 2026 | AI Engineer Roadmap | How to Become an AI Engineer", "13: Mastery 2026"},
            {"uRGEEULzzik", "AI & ML Engineer Roadmap For 2026 | Step-by-Step Guide for Beginners | AI & ML Roadmap", "13: Mastery 2026"},
            {"BXoKOb6TJlw", "AI Engineer Roadmap 2026 \uD83D\uDE80 | Step-by-Step", "13: Mastery 2026"}
        };

        List<Lesson> aiLessons = new ArrayList<>();
        for (String[] v : aiVideos) {
            Lesson l = new Lesson();
            l.setVideoUrl(v[0]);
            l.setTitle(v[1]);
            l.setModule(v[2]);
            l.setDescription("Explore: " + v[1]);
            l.setDuration("45:00");
            l.setCourse(aiCourse);
            aiLessons.add(l);
        }
        aiCourse.setLessons(aiLessons);
        courseRepository.save(aiCourse);
        
        System.out.println("Database successfully seeded with 2 Massive Advanced Courses!");

        // 3. Seed MERN Stack Quiz Questions
        Question q1 = new Question();
        q1.setText("What does MERN stand for?");
        q1.setOptions(Arrays.asList("MongoDB, Express, React, Node", "MySQL, Express, React, Node", "MongoDB, Ember, React, Node", "MariaDB, Express, Ruby, Node"));
        q1.setCorrectOptionIndex(0);
        q1.setExplanation("MERN is a software stack that includes MongoDB, Express.js, React, and Node.js.");
        q1.setCourse(mernCourse);

        Question q2 = new Question();
        q2.setText("Which port does a React development server typically run on by default?");
        q2.setOptions(Arrays.asList("8080", "4200", "3000", "5000"));
        q2.setCorrectOptionIndex(2);
        q2.setExplanation("Create React App and Vite typically default to port 3000 or 5173, but historically React uses 3000.");
        q2.setCourse(mernCourse);

        Question q3 = new Question();
        q3.setText("In MongoDB, what is the equivalent of a Table in a relational database?");
        q3.setOptions(Arrays.asList("Row", "Document", "Collection", "Column"));
        q3.setCorrectOptionIndex(2);
        q3.setExplanation("A Collection in MongoDB groups related documents together, similar to how a Table groups rows in SQL.");
        q3.setCourse(mernCourse);

        Question q4 = new Question();
        q4.setText("Which package is commonly used to create models and schemas for MongoDB in a Node.js environment?");
        q4.setOptions(Arrays.asList("Sequelize", "Mongoose", "Prisma", "TypeORM"));
        q4.setCorrectOptionIndex(1);
        q4.setExplanation("Mongoose provides a straight-forward, schema-based solution to model user data for MongoDB.");
        q4.setCourse(mernCourse);

        Question q5 = new Question();
        q5.setText("What hook in React is used to perform side effects in functional components?");
        q5.setOptions(Arrays.asList("useState", "useMemo", "useEffect", "useReducer"));
        q5.setCorrectOptionIndex(2);
        q5.setExplanation("useEffect is the hook designed to handle side effects like data fetching or manual DOM mutations.");
        q5.setCourse(mernCourse);

        questionRepository.saveAll(Arrays.asList(q1, q2, q3, q4, q5));
        
        Question q6 = new Question();
        q6.setText("What is the main purpose of Express.js in the MERN stack?");
        q6.setOptions(Arrays.asList("Managing database clusters", "Handling client-side rendering", "Building RESTful web services and APIs", "Compiling React code into plain Javascript"));
        q6.setCorrectOptionIndex(2);
        q6.setExplanation("Express is a minimal native backend framework for Node.js commonly used to build APIs and handle server-side routing.");
        q6.setCourse(mernCourse);

        Question q7 = new Question();
        q7.setText("Which React hook should be used to manage complex component state logic with multiple sub-values?");
        q7.setOptions(Arrays.asList("useContext", "useReducer", "useCallback", "useRef"));
        q7.setCorrectOptionIndex(1);
        q7.setExplanation("useReducer is preferable to useState when you have complex state logic that involves multiple sub-values or when the next state depends on the previous one.");
        q7.setCourse(mernCourse);

        Question q8 = new Question();
        q8.setText("How does Node.js handle concurrency despite being single-threaded?");
        q8.setOptions(Arrays.asList("It spins up multiple threads under the hood using a thread-pool.", "It uses a non-blocking asynchronous event loop.", "It relies on the operating system to distribute requests.", "It blocks the thread until IO operations finish."));
        q8.setCorrectOptionIndex(1);
        q8.setExplanation("Node relies heavily on its Event Loop to execute non-blocking operations asynchronously, assigning heavy I/O to system layers.");
        q8.setCourse(mernCourse);

        Question q9 = new Question();
        q9.setText("In Express, how do you handle incoming JSON payload data from a POST request body?");
        q9.setOptions(Arrays.asList("app.use(express.json())", "app.parse(JSON)", "require('json-parser')", "It is done automatically by default."));
        q9.setCorrectOptionIndex(0);
        q9.setExplanation("Since Express v4.16+, you must use the built-in express.json() middleware to recognize the incoming Request Object as a JSON Object.");
        q9.setCourse(mernCourse);

        Question q10 = new Question();
        q10.setText("What is a correct way to start a new React project in 2024?");
        q10.setOptions(Arrays.asList("npx create-react-app my-app", "npm init react-project", "npm create vite@latest my-app -- --template react", "react init my-app"));
        q10.setCorrectOptionIndex(2);
        q10.setExplanation("While CRA used to be standard, Vite or frameworks like Next.js are the modern recommended approaches for initiating a React tree.");
        q10.setCourse(mernCourse);

        questionRepository.saveAll(Arrays.asList(q6, q7, q8, q9, q10));
        
        // 4. Seed Next-Gen AI Quiz Questions
        Question q11 = new Question();
        q11.setText("What is the primary function of the Activation Function in a multi-layer perceptron?");
        q11.setOptions(Arrays.asList("To linearize the output of each neuron layer.", "To introduce non-linearity, allowing the model to learn complex patterns.", "To normalize the weights before the backpropagation step.", "To prevent overfitting by dropping random neurons."));
        q11.setCorrectOptionIndex(1);
        q11.setExplanation("Without non-linear activation functions, a deep neural network behaves exactly like a single-layer linear regression model.");
        q11.setCourse(aiCourse);

        Question q12 = new Question();
        q12.setText("In transformer architectures (like GPT), what is the purpose of the 'Self-Attention' mechanism?");
        q12.setOptions(Arrays.asList("To align input images with output labels.", "To dynamically weigh the importance of different words in a sequence regardless of distance.", "To perform gradient clipping automatically.", "To compress the model weights for mobile devices."));
        q12.setCorrectOptionIndex(1);
        q12.setExplanation("Self-attention allows the model to look at the entire sequence and assign a weight to each token to understand context and relationships.");
        q12.setCourse(aiCourse);

        Question q13 = new Question();
        q13.setText("Which algorithm is primarily used for training deep neural networks by calculating the gradient of the loss function?");
        q13.setOptions(Arrays.asList("K-Means Clustering", "Backpropagation", "Random Forest", "Principal Component Analysis"));
        q13.setCorrectOptionIndex(1);
        q13.setExplanation("Backpropagation computes the gradient of the loss function with respect to the weights by applying the chain rule of calculus.");
        q13.setCourse(aiCourse);

        Question q14 = new Question();
        q14.setText("In reinforcement learning, what is the entity that takes actions in an environment to maximize cumulative reward?");
        q14.setOptions(Arrays.asList("The Generator", "The Discriminator", "The Agent", "The Oracle"));
        q14.setCorrectOptionIndex(2);
        q14.setExplanation("The Agent is the decision-maker in RL that learns an optimum policy by interacting with the environment.");
        q14.setCourse(aiCourse);

        Question q15 = new Question();
        q15.setText("What architecture is composed of a Generator and a Discriminator competing against each other?");
        q15.setOptions(Arrays.asList("Recurrent Neural Networks (RNN)", "Convolutional Neural Networks (CNN)", "Generative Adversarial Networks (GAN)", "Autoencoders"));
        q15.setCorrectOptionIndex(2);
        q15.setExplanation("GANs consist of a generator creating fake data and a discriminator trying to distinguish it from real data in a zero-sum game.");
        q15.setCourse(aiCourse);

        Question q16 = new Question();
        q16.setText("What does the 'learning rate' hyperparameter control in gradient descent?");
        q16.setOptions(Arrays.asList("The number of layers in the network.", "The size of the steps taken towards the minimum of the loss function.", "The number of epochs it takes to overfit.", "The batch size applied to the data loader."));
        q16.setCorrectOptionIndex(1);
        q16.setExplanation("Learning rate determines how drastically the model's weights are updated during each iteration of backpropagation.");
        q16.setCourse(aiCourse);

        Question q17 = new Question();
        q17.setText("Which NLP tokenization technique breaks words into sub-words to handle out-of-vocabulary terms effectively?");
        q17.setOptions(Arrays.asList("Word2Vec", "Byte-Pair Encoding (BPE)", "Bag-of-Words", "TF-IDF"));
        q17.setCorrectOptionIndex(1);
        q17.setExplanation("BPE (and WordPiece/SentencePiece) merged frequent pairs of characters into sub-words, dramatically reducing vocabulary size and handling unknown words.");
        q17.setCourse(aiCourse);

        Question q18 = new Question();
        q18.setText("What problem do 'Skip Connections' (Residual connections) solve effectively in very deep networks?");
        q18.setOptions(Arrays.asList("Vanishing Gradient Problem", "Exploding Gradient Problem", "Dataset Imbalance", "Memory Leaks"));
        q18.setCorrectOptionIndex(0);
        q18.setExplanation("Residual connections provide an alternative shortcut path for gradients to bypass layers, directly combatting the vanishing gradient problem.");
        q18.setCourse(aiCourse);

        Question q19 = new Question();
        q19.setText("In Large Language Models, what is 'Temperature' used to control during generation?");
        q19.setOptions(Arrays.asList("The maximum sequence length.", "The hardware GPU thermal limits.", "The randomness and creativity of the generated tokens.", "The precision of the floating point weights."));
        q19.setCorrectOptionIndex(2);
        q19.setExplanation("Higher temperature flattens the prompt probability distribution resulting in more diverse/random outputs. Lower temperature makes it more deterministic.");
        q19.setCourse(aiCourse);

        Question q20 = new Question();
        q20.setText("What technique modifies a pre-trained LLM using human feedback to better align with user instructions?");
        q20.setOptions(Arrays.asList("Data Augmentation", "RLHF (Reinforcement Learning from Human Feedback)", "K-Fold Cross Validation", "Singular Value Decomposition"));
        q20.setCorrectOptionIndex(1);
        q20.setExplanation("RLHF trains a reward model based on human preferences and using PPO to optimize the language model's policy.");
        q20.setCourse(aiCourse);

        questionRepository.saveAll(Arrays.asList(q11, q12, q13, q14, q15, q16, q17, q18, q19, q20));
        System.out.println("Database successfully seeded with Full Quiz Content!");
    }
}

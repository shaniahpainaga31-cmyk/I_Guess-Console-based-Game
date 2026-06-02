
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class iguess {

    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);

        // ==================Users================
        String[] usernames = new String[20];
        String[] passwords = new String[20];
        int[] userScores = new int[20];
        int[] userLevels = new int[20];
        int userCount = 0;
        int currentIndex = -1;

        // Word lists: category x difficulty x words
        String[][][] words = {
            {
                //Animals
                {"cat","dog","pig","duck","lion","tiger","bear","horse","cow","monkey","frog","bird","butterfly","snake","bee",
                "fish","rat","chicken","goat","rabbit","mouse","elephant","giraffe","zebra","deer","fish","turtle","ant","spider",
                "dolphin","whale","shark","camel","donkey","crocodile","alligator","penguin","owl","eagel","parrot","bat","fox","wolf",
                "squirrel","rooster","turkey","goldfish","catfish","pigeon","carabao","eel","tuna","seal","mole","goose","ferret","iguana",
                "jellyfidh","starfish","crab","lobster","shrimp","mussel","oyster","clam","squid","octopus","ostrich","sea urchin","sea cucumber"}, 
                
                {"kangaroo","panda","koala","hippopotamus","rhinocerus","Flamigo","peacock","hummingbird","falcon","vulture","seagull","swan",
                "otter","raccoon","skunk","beaver","headgehog","chinchilla","llama","alpaca","hyena","meerkat","porcupine","chameleon","sea lion",
                "walrus", "manta ray","swordfish","heron","toucan","badger","lynx"}, 
               
                {"platypus","narwhal","okapi","axolotl","pangolin","red panda","snow leopard","arctic fox","maned wolf","komodo dragon","monitor lizard",
                "galapagos tortoise","tapir","cassowary","shoebill","kookaburra","saiga antelope","carcal","wolverine","capybarra","salamander",}
            },
            
            
            {
                //fruits
               {"apple","banana","kiwi","mango","papaya","orange","grape","lemon","lime","pear","peach","plum","cherry","strawberry","watermelon",
                "pineapple","coconut","avocado","fig","tangerine","mandarin","grapefruit","apricot","nectarine","melon","cantaloupe","honeydew"}, 
        
                {"pomegranate","blueberry","raspberry","blackberry","cranberry","guava","passion fruit","lychee","star fruit","dragon fruit",
                 "persimmon","kumquat","gooseberry","mulberry","date","acai","soursop","pomelo","plantain","durian","breadfruit","rambutan"}, 
        
                {"pitaya","longan","feijoa","mangosteen","ugli fruit","salak","jabuticaba","cupuacu","ackee","finger lime","miracle fruit",
                 "horned melon","cherimoya","cloudberry","pawpaw","sapote","tamarind","marula","physalis","kiwano"}
            },
            
            { //countries
                { "United States", "United Kingdom", "Canada", "Australia", "China", "Japan",
                  "Germany", "France", "Italy", "India", "Brazil", "Mexico", "Russia", "South Korea",
                  "Spain", "Egypt", "Thailand", "Argentina", "South Africa", "Saudi Arabia",
                  "Turkey", "Indonesia", "Vietnam", "Nigeria", "Philippines"},
                
            { 
                  "Portugal", "Greece", "Norway", "Sweden", "Finland", "Denmark",
                  "Austria", "Switzerland", "Poland", "Czech Republic", "Hungary", "Romania",
                  "Bulgaria", "Serbia", "Croatia", "Slovakia", "Belarus", "Ukraine",
                  "Morocco", "Kenya", "Algeria", "Tunisia", "Peru", "Chile", "Colombia"  }
  ,
            { 
                  "Bhutan", "Maldives", "Brunei", "Liechtenstein", "Luxembourg", "Monaco",
                  "Andorra", "San Marino", "Seychelles", "Vanuatu", "Palau", "Comoros",
                  "Djibouti", "Kiribati", "Tonga", "Micronesia", "Marshall Islands", "Eswatini",
                  "Timor-Leste", "Saint Kitts and Nevis", "Saint Lucia", "Saint Vincent and the Grenadines",
                  "Antigua and Barbuda", "Grenada", "Dominica"}
              },
            
        };
        
        //=====List Of Hints======
        String [][][] hints={
            
            {//animals
                {"I purr when happy and chase mice at night. Who am I?",        //cat
                    "I guard the house and wag my tail. Who am I?",             //dog
                 "I’m pink and round, I love the mud. What am I?",              //pig
                 "I swim on ponds and say “quack.” What am I?",                 //duck
                 "I roar so loud, they call me king. What am I?",               //lion
                 "I roar so loud, they call me king. What am I?",               //tiger
                "Big and furry, I love sweet honey. What am I?",                //bear
                "I run with speed and carry riders. What am I?",                //horse
                "I give you milk and eat the grass. What am I?",                //cow
                "I swing on trees and love bananas. What am I?",                //monkey
                "Green jumper that croaks at night. What am I?",                //frog
                "Wings on my back help me fly. What am I?",                     //bird
                "Colorful wings, once a crawling worm. What am I?",             //butterfly
                "I have no legs but move with ease. What am I?",                //snake
                "I make honey and carry a sting. What am I?",                   //bee
            "I swim in water and breathe through gills. What am I?",               // fish
            "I squeak and love cheese. Who am I?",                                 // rat
            "I lay eggs and crow at dawn. What am I?",                             // chicken
            "I provide milk and often wear a small bell. What am I?",              // goat
            "I hop fast and have long ears. Who am I?",                            // rabbit
            "I’m tiny, quiet, and love hiding in houses. Who am I?",               // mouse
            "I’m big, gray, and have a long trunk. Who am I?",                     // elephant
            "I have a long neck and eat leaves from tall trees. Who am I?",        // giraffe
            "I have black-and-white stripes. Who am I?",                           // zebra
            "I have antlers and run in forests. Who am I?",                        // deer
            "I swim all day and breathe underwater. Who am I?",                    //fish
            "I crawl slowly with a shell on my back. Who am I?",                   // turtle
            "I’m very tiny, but I can carry objects bigger than me. Who am I?",    // ant
            "I spin webs and have eight legs. Who am I?",                          // spider
            "I am a smart sea mammal that loves to jump. What am I?",              // dolphin
            "I am the largest creature that swims in the ocean. Who am I?",        // whale
            "I have sharp teeth and live in the ocean. Who am I?",                 // shark
            "I have a long neck and walk in deserts. Who am I?",                   // camel
            "I help carry loads and go “hee-haw.” Who am I?",                      // donkey
            "I live in rivers and snap with big jaws. Who am I?",                  // crocodile
            "I look like a crocodile but live in swamps. Who am I?",               // alligator
            "I can’t fly but I waddle on ice. Who am I?",                          // penguin
            "I stay awake at night and say “hoot.” Who am I?",                     // owl
            "I’m a strong bird with sharp talons. Who am I?",                      // eagle
            "I can copy sounds and love to talk. Who am I?",                       // parrot
            "I fly at night and hang upside down. Who am I?",                      // bat
            "I am sly with a bushy tail. Who am I?",                               // fox
            "I howl at the moon. Who am I?",                                       // wolf
            "I collect nuts and climb trees. Who am I?",                           // squirrel
            "I crow loudly every morning. Who am I?",                              // rooster
            "I say “gobble-gobble.” Who am I?",                                    // turkey
            "I’m a small orange fish often kept as a pet. Who am I?",              // goldfish
            "I’m a fish with whiskers on my face. Who am I?",                      // catfish
            "I fly over cities and eat crumbs. Who am I?",                         // pigeon
            "I help farmers plow rice fields. Who am I?",                          // carabao
            "I’m slippery and look like a long snake in water. Who am I?",         // eel
            "I’m a large fish often used for sashimi. Who am I?",                  // tuna
            "I clap my flippers and live in cold seas. Who am I?",                 // seal
            "I dig tunnels underground. Who am I?",                                 // mole
            "I honk loudly and migrate in groups. Who am I?",                       // goose
            "I’m long, furry, and playful. Who am I?",                              // ferret
            "I’m a green lizard often kept as a pet. Who am I?",                    // iguana
            "I have tentacles and sting in the ocean. Who am I?",                   // jellyfish
            "I live in the ocean and look like a star. Who am I?",                  // starfish
            "I walk sideways with claws. Who am I?",                                // crab
            "I’m a red sea creature with big claws. Who am I?",                     // lobster
            "I’m small and pink/orange and love to swim in groups. Who am I?",             // shrimp
            "I live inside a shell and attach to rocks. Who am I?",                 // mussel
            "I can make pearls and live in a shell. Who am I?",                     // oyster
            "I live in sand and hide in two shells. Who am I?",                     // clam
            "I squirt ink and have long arms. Who am I?",                           // squid
            "I have eight arms and love squeezing into spaces. Who am I?",          // octopus
            "I am the biggest bird that cannot fly. Who am I?",                     // ostrich
            "I am spiky and live in the ocean. Who am I?",                          // sea urchin
            "I look like a soft tube on the ocean floor. Who am I?"                 // sea cucumber
        },

        {   // Level 2
            "I jump high and carry babies in my pouch. Who am I?",                  // kangaroo
            "I’m black and white and love eating bamboo. Who am I?",                // panda
            "I sleep in trees and love eucalyptus. Who am I?",                      // koala
            "I’m big, heavy, and love staying in the water. Who am I?",             // hippopotamus
            "I have a horn on my nose. Who am I?",                                  // rhinoceros
            "I stand on one leg and am bright pink. Who am I?",                     // flamingo
            "I spread my colorful tail like a fan. Who am I?",                      // peacock
            "I hover in place by flapping my wings fast. Who am I?",                // hummingbird
            "I fly fast and hunt small animals. Who am I?",                         // falcon
            "I circle high in the sky and eat leftovers. Who am I?",                // vulture
            "I love the ocean breeze and fly over beaches. Who am I?",              // seagull
            "I glide gracefully on the water. Who am I?",                           // swan
            "I crack shells on my belly using a rock. Who am I?",                   // otter
            "I have a mask-like face and steal food from trash bins. Who am I?",    // raccoon
            "I spray a stinky smell when in danger. Who am I?",                     // skunk
            "I build dams in rivers. Who am I?",                                    // beaver
            "I’m tiny, round, and covered with spikes. Who am I?",                  // hedgehog
            "I’m a fluffy rodent with soft fur. Who am I?",                         // chinchilla
            "I spit when angry and help carry loads. Who am I?",                    // llama
            "I’m fluffy and related to llamas. Who am I?",                          // alpaca
            "I laugh like a human. Who am I?",                                      // hyena
            "I stand tall and look out for danger. Who am I?",                      // meerkat
            "I’m covered in sharp quills. Who am I?",                               // porcupine
            "I change colors to blend in. Who am I?",                               // chameleon
            "I bark loudly and balance a ball on my nose. Who am I?",               // sea lion
            "I’m big, tusked, and live in the Arctic. Who am I?",                   // walrus
            "I look like I’m flying underwater. Who am I?",                          // manta ray
            "I have a long pointed bill and swim fast. Who am I?",                   // swordfish
            "I stand on long legs in swamps. Who am I?",                             // heron
            "I have a huge colorful beak. Who am I?",                                // toucan
            "I dig and live underground with a black-and-white face. Who am I?",     // badger
            "I look like a wild cat with short ears. Who am I?"                      // lynx
        },

        {   // Level 3
            "I lay eggs and have a duck-like bill. Who am I?",                       // platypus
            "I have a long horn and live in icy waters. Who am I?",                  // narwhal
            "I look like a zebra mixed with a giraffe. Who am I?",                   // okapi
            "I smile underwater and can regrow limbs. Who am I?",                    // axolotl
            "I’m covered in scales like armor. Who am I?",                            // pangolin
            "I look like a raccoon but red and smaller. Who am I?",                  // red panda
            "I have beautiful white fur and live in snowy mountains. Who am I?",     // snow leopard
            "I’m a white fox that changes color in winter. Who am I?",               // arctic fox
            "I’m a wild dog with long legs and red fur. Who am I?",                  // maned wolf
            "I’m the largest lizard. Who am I?",                                     // komodo dragon
            "I’m a large lizard that can climb trees. Who am I?",                    // monitor lizard
            "I am a giant tortoise from a famous island chain. Who am I?",           // galapagos tortoise
            "I look like a pig and a horse combined. Who am I?",                     // tapir
            "I am a dangerous bird with a helmet-like head. Who am I?",              // cassowary
            "I have a giant shoe-shaped bill. Who am I?",                            // shoebill
            "I laugh loudly and live in Australia. Who am I?",                       // kookaburra
            "I have a strange curved nose and live in herds. Who am I?",             // saiga antelope
            "I’m a wild cat with pointed ears. Who am I?",                            // caracal
            "I’m strong and related to badgers. Who am I?",                           // wolverine
            "I’m the largest rodent in the world. Who am I?",                         // capybara
            "I’m slimy and can live on land or water. Who am I?"                     // salamander
        }
    },
            
            { // Fruits
        {
            
// Easy
            "I keep the doctor away. What am I?",                  // apple
            "I am long, yellow, and monkeys love me. What am I?",   // banana
            "I am small, green, and fuzzy. What am I?",            // kiwi
            "I am tropical, orange inside, and sweet. What am I?",  // mango
            "I am tropical, orange flesh, seeds in the middle. What am I?", // papaya
            "I am round and citrusy, often used for juice. What am I?",    // orange
            "I grow in bunches and come in purple or green. What am I?",   // grape
            "I am sour and yellow. What am I?",                           // lemon
            "I am sour and green. What am I?",                             // lime
            "I am sweet, green or yellow, often in desserts. What am I?",  // pear
            "I have a fuzzy skin and sweet orange flesh. What am I?",       // peach
            "I am small, round, purple or red, and sweet. What am I?",      // plum
            "I am red, small, and have seeds on the outside. What am I?",   // cherry
            "I am red, juicy, and often on desserts. What am I?",           // strawberry
            "I am big, green outside, red inside, many seeds. What am I?",  // watermelon
            "I have spiky skin and sweet yellow inside. What am I?",        // pineapple
            "I grow on palm trees and have a hard shell. What am I?",       // coconut
            "I am green inside, creamy, and healthy fat. What am I?",       // avocado
            "I am small, sweet, and often dried. What am I?",               // fig
            "I am small, citrus, and often in winter. What am I?",          // tangerine
            "I am orange, small, and a type of mandarin. What am I?",       // mandarin
            "I am large, citrus, bitter-sweet. What am I?",                 // grapefruit
            "I am orange, small, and stone fruit. What am I?",              // apricot
            "I am similar to peach but smooth. What am I?",                 // nectarine
            "I am juicy and green, often eaten in slices. What am I?",      // melon
            "I am orange, musky, and round. What am I?",                    // cantaloupe
            "I am green, sweet, and a type of melon. What am I?"            // honeydew
        },
        { // Medium
            "I am red, jewel-like, and full of seeds. What am I?",          // pomegranate
            "I am tiny, blue, and often on pancakes. What am I?",           // blueberry
            "I am red, tart, and often in desserts. What am I?",            // raspberry
            "I am dark, sweet, and in pies. What am I?",                    // blackberry
            "I am red, small, and used in sauces. What am I?",              // cranberry
            "I am tropical, green inside, pink outside. What am I?",         // guava
            "I am tropical, orange inside, aromatic. What am I?",           // passion fruit
            "I am small, red, and exotic. What am I?",                      // lychee
            "I am yellow, star-shaped. What am I?",                          // star fruit
            "I am exotic, pink flesh, scaly outside. What am I?",           // dragon fruit
            "I am orange, sweet, and in autumn. What am I?",                // persimmon
            "I am tiny, citrus, and sour. What am I?",                      // kumquat
            "I am small, green, and tart. What am I?",                      // gooseberry
            "I am dark, sweet, and used in jams. What am I?",               // mulberry
            "I am sweet, chewy, and dried. What am I?",                      // date
            "I am tiny, dark red, and antioxidant-rich. What am I?",        // acai
            "I am tropical, creamy, and exotic. What am I?",                // soursop
            "I am large, citrus, and greenish-yellow. What am I?",          // pomelo
            "I look like a banana but not sweet. What am I?",               // plantain
            "I am strong-smelling, creamy, and tropical. What am I?",       // durian
            "I am large, starchy, tropical. What am I?",                    // breadfruit
            "I am hairy, red, and tropical. What am I?",                    // rambutan
        },
        { // Hard
            "I am pink, spiky, and exotic. What am I?",                     // pitaya
            "I am small, brown, and sweet. What am I?",                      // longan
            "I am green, aromatic, and tropical. What am I?",                // feijoa
            "I am purple, sweet, and tropical. What am I?",                  // mangosteen
            "I am ugly outside, sweet inside. What am I?",                   // ugli fruit
            "I am reddish-brown, scaly, and tropical. What am I?",           // salak
            "I grow in Brazil, tiny purple. What am I?",                      // jabuticaba
            "I am Brazilian, creamy, tropical. What am I?",                  // cupuacu
            "I am Caribbean, yellow, and tropical. What am I?",              // ackee
            "I am tiny, green, and sour. What am I?",                         // finger lime
            "I change taste perception. What am I?",                          // miracle fruit
            "I have spikes and orange inside. What am I?",                     // horned melon
            "I am creamy, tropical, and custard-like. What am I?",           // cherimoya
            "I am rare, red, and Arctic. What am I?",                          // cloudberry
            "I am soft, tropical, and sweet. What am I?",                     // pawpaw
            "I am brown, tropical, and sweet. What am I?",                     // sapote
            "I am sour, tropical, and a pod. What am I?",                      // tamarind
            "I am African, yellow, and tropical. What am I?",                 // marula
            "I am small, orange, and exotic. What am I?",                     // physalis
            "I am spiky, orange, and exotic. What am I?"                      // kiwano
        }
    },

    { // Countries
        { // Easy
            "I have 50 stars on my flag and a famous statue in New York.",       // United States
            "I am made of four nations and have a famous clock called Big Ben.",  // United Kingdom
            "I am big, cold, and my symbol is a red leaf.",                       // Canada
            "I have kangaroos, the Outback, and a famous opera house.",           // Australia
            "I have the Great Wall and the largest population.",                  // China
            "I am an island nation with cherry blossoms and Mount Fuji.",         // Japan
            "I make cars, beer, and celebrate Oktoberfest.",                       // Germany
            "I have the Eiffel Tower and am famous for croissants.",              // France
            "I have pizza, pasta, and the Colosseum.",                             // Italy
            "I have the Taj Mahal and a festival of colors called Holi.",         // India
            "I have the Amazon Rainforest and Carnival celebrations.",            // Brazil
            "I have tacos, pyramids, and celebrate Dia de los Muertos.",           // Mexico
            "I am the largest country in the world, spanning Europe and Asia.",   // Russia
            "I have K-pop, kimchi, and a high-tech city called Seoul.",            // South Korea
            "I have flamenco dancing and a famous festival called La Tomatina.",  // Spain
            "I have pyramids and the Nile River.",                                 // Egypt
            "I have beautiful beaches, temples, and spicy food.",                  // Thailand
            "I have tango, beef, and Patagonia’s icy lands.",                      // Argentina
            "I have Table Mountain and a wildlife safari.",                        // South Africa
            "I have vast deserts and the holy city of Mecca.",                     // Saudi Arabia
            "I connect Europe and Asia, famous for Istanbul and kebabs.",          // Turkey
            "I have thousands of islands and Bali is one of them.",                // Indonesia
            "I am famous for pho and Ha Long Bay.",                                 // Vietnam
            "I am Africa’s most populous country and home to Nollywood.",          // Nigeria
            "I am an archipelago with over 7,000 islands."                          // Philippines
        },
        { // Medium
            "I’m west of Spain, famous for port wine and fado music.",             // Portugal
            "I have ancient temples and islands like Santorini.",                   // Greece
            "I have fjords, northern lights, and Viking history.",                 // Norway
            "I make IKEA, ABBA, and winter saunas.",                                // Sweden
            "I have thousands of lakes and Santa Claus lives here.",                // Finland
            "I have the Little Mermaid statue and Lego was born here.",            // Denmark
            "I have Mozart, Alps, and classical music.",                             // Austria
            "I have chocolate, watches, and Alps mountains.",                        // Switzerland
            "I have Krakow, pierogi, and a rich history in Europe.",                // Poland
            "I have Prague and famous castles.",                                     // Czech Republic
            "I have Budapest and famous thermal baths.",                              // Hungary
            "I have Dracula legends and Transylvania.",                                // Romania
            "I have rose valleys and the Black Sea coast.",                            // Bulgaria
            "I have Belgrade and rivers like the Danube.",                              // Serbia
            "I have a beautiful coastline along the Adriatic Sea.",                     // Croatia
            "I have castles and the Tatra mountains.",                                    // Slovakia
            "I am east of Poland, with forests and Minsk as capital.",                    // Belarus
            "I have Kyiv and famous sunflower fields.",                                    // Ukraine
            "I have deserts, Marrakech, and camels.",                                      // Morocco
            "I have safaris and the Great Rift Valley.",                                     // Kenya
            "I am the largest country in Africa by land.",                                    // Algeria
            "I have desert lands and ancient Carthage ruins.",                                 // Tunisia
            "I have Machu Picchu and the Andes mountains.",                                     // Peru
            "I stretch along South America’s western coast.",                                    // Chile
            "I produce coffee and colorful Cartagena streets."                                   // Colombia
        },
        { // Hard
            "I measure happiness and live in the Himalayas.",                        // Bhutan
            "I am made of tiny islands in the Indian Ocean.",                         // Maldives
            "I’m a wealthy small country on Borneo island.",                          // Brunei
            "I’m tiny, between Switzerland and Austria.",                              // Liechtenstein
            "I’m small, rich, and speak French, German, and Luxembourgish.",           // Luxembourg
            "I have casinos and a famous Grand Prix.",                                  // Monaco
            "I’m a tiny mountainous country between France and Spain.",                // Andorra
            "I am one of the world’s smallest countries, surrounded by Italy.",        // San Marino
            "I am an island paradise in the Indian Ocean.",                              // Seychelles
            "I am a Pacific island nation with volcanoes.",                              // Vanuatu
            "I am a small island country in Micronesia.",                                 // Palau
            "I am an island nation between Madagascar and Africa.",                        // Comoros
            "I sit at the Horn of Africa near the Red Sea.",                                // Djibouti
            "I am spread across the Pacific Ocean with many small islands.",               // Kiribati
            "I am a Polynesian kingdom of islands in the Pacific.",                        // Tonga
            "I am a small island nation in the western Pacific.",                            // Micronesia
            "I am a tiny group of coral islands in the Pacific.",                             // Marshall Islands
            "I am a small African kingdom, formerly called Swaziland.",                      // Eswatini
            "I share an island with Indonesia and gained independence recently.",            // Timor-Leste
            "I am a twin-island country in the Caribbean.",                                     // Saint Kitts and Nevis
            "I have volcanic beaches in the Caribbean.",                                        // Saint Lucia
            "I am a chain of islands in the Caribbean.",                                        // Saint Vincent and the Grenadines
            "I am two islands famous for beaches and tourism.",                                   // Antigua and Barbuda
            "I am the “Island of Spice” in the Caribbean.",                                       // Grenada
            "I am the nature island of the Caribbean with waterfalls."                             // Dominica
        }
    },
        
 };
        
        
        
        
        String[] categoryNames = {"Animals","Fruits","Country",};
        Random rand = new Random();
        
//===========================User Account Menu==================
        while(true){
            System.out.println("\n=== Welcome to I Guess ===");
            System.out.println("[1] Login");
            System.out.println("[2] Sign Up");
            System.out.println("[3] Display All Users");
            System.out.println("[4] Exit");
            System.out.print("Choice: ");

            int choice = -1;
            
            // ================handle accidental enter==============
            while(true){ 
                String input = s.nextLine();
                if(input.isEmpty()){ 
                    System.out.print("Enter a number: "); 
                continue;
                }
                
                try { 
                    choice = Integer.parseInt(input); 
                break;
                
                }
                catch(NumberFormatException e){
                    System.out.print("Invalid! Enter a number: "); }
            }

            //===========================Exit=========================
            if(choice==4){ System.out.println("Exiting... Goodbye!"); 
            break; 
}

            // ---------------- Login -----------------
            if(choice==1){
                System.out.print("Username: "); 
                String user = s.nextLine();
                
                System.out.print("Password: "); 
                String pass = s.nextLine();
                
                boolean found=false;
                for(int i=0;i<userCount;i++){
                    if(usernames[i].equals(user) && passwords[i].equals(pass)){
                        currentIndex=i;
                        found=true;
                        break;
                    }
                }
                
                if(found){
                    System.out.println("Welcome " + usernames[currentIndex]+"!");
                    
                    // ----------------------- Game Menu -------------------
                    boolean inGameMenu = true;
                    while(inGameMenu){
                        System.out.println("\n=== Game Menu ===");
                        System.out.println("[1] Play Hangman");
                        System.out.println("[2] Create Custom Category");
                        System.out.println("[3] View Account Status");
                        System.out.println("[4] Leaderboard");
                        System.out.println("[5] Delete Account");
                        System.out.println("[6] Logout");
                        System.out.print("Choice: ");

                        int gmChoice=-1;
                        
                        //--------------Accidental Inputs------
                        while(true){
                            String inpt = s.nextLine();
                            
                            if(inpt.isEmpty()){ 
                                System.out.print("Enter a number: "); 
                            continue;
                            }
                            try{ 
                                gmChoice=Integer.parseInt(inpt); 
                                break;
}
                            catch(NumberFormatException e){ 
                                System.out.print("Invalid! Enter a number: "); 
                            }
                        }

                        // --------------Play Hangman --------------
                        if(gmChoice==1){
                            boolean keepPlaying=true;
                            while(keepPlaying){
                                int cat = rand.nextInt(words.length);
                                String catName = categoryNames[cat];
                                
                                //difficulty apperance base on the players current level
                                int lvl;
                                int playerlvl=userLevels[currentIndex];
                                
                                if(playerlvl<=50){
                                    lvl=0; //easy
                                }else if (playerlvl<=100){
                                    lvl=rand.nextInt(2); //medium & easy
                                }else {
                                    lvl=rand.nextInt(3); //hard & medium & easy
                                }
                                
                                //scoring in different levels
                                String diffName = (lvl==0?"Easy":lvl==1?"Medium":"Hard");
                                int points = (lvl==0?5: lvl==1?15:30);

                                System.out.println("\nCategory: "+catName+" | Difficulty: "+diffName);
                                
                                int wordIndex=rand.nextInt(words[cat][lvl].length);
                                String word = words[cat][lvl][wordIndex];
                                
                                //Get the corresponding hints   
                                String hint=hints[cat][lvl][wordIndex];
                                
                                char[] secret = word.toLowerCase().toCharArray();
                                char[] revealed = new char[secret.length];
                                
                                //Syntax in ignoring the space
                                for(int i=0;i<secret.length;i++){
                                    if (secret[i]==' '){//space in words
                                    revealed[i]=' ';// hide spaces
                                }else{
                                     revealed[i] = '_'; // hide letter
                                        }
                                }
                                
                                
                                //show hints
                                System.out.println("Hint: " + hint);
                                
                                
                                //Gueessing Letter 
                                int wrong=0, maxWrong=5;
                                while(wrong<maxWrong && !Arrays.equals(secret,revealed)){
                                    System.out.print("Word: "); 
                                    for(char c: revealed) {
                                        System.out.print(c+" ");
                                    }
                                    System.out.print("\nGuess a letter: ");
                                    String gInput="";
                                    
                                    while(true){
                                        gInput=s.nextLine().toLowerCase();
                                        if(gInput.isEmpty()){ 
                                            System.out.print("Enter a letter: "); 
                                        continue;
                                   }
                                        if(gInput.length()!=1 || !Character.isLetter(gInput.charAt(0))) { 
                                            System.out.print("Enter a single letter: "); 
                                            continue;
                                        }
                                        break;
                                    }
                                    
                                    char guess = gInput.charAt(0);
                                    boolean correct=false;
                                    for(int i=0;i<secret.length;i++){
                                        if(secret[i]==guess && revealed[i]=='_'){ 
                                            revealed[i]=guess; 
                                            correct=true; 
                                        }
                                    }
                                    
                                    if(!correct) {
                                        wrong++;                                   
                                    System.out.println(correct?"Correct!":"Wrong! "+wrong+"/"+maxWrong);
                                    }
                                }
                                
                                if(Arrays.equals(secret,revealed)){
                                    System.out.println("You guessed it! Word: "+word);
                                    userScores[currentIndex]+=points;
                                    System.out.println("Points earned: "+points);
                                } else {
                                    System.out.println("Game Over! Word: "+word);
                                }

                                int[] thresholds = {0,10,15,20,25,30,35,400,450,500,600};
                                int level = userLevels[currentIndex];
                                if(level<thresholds.length && userScores[currentIndex]>=thresholds[level]){
                                    userLevels[currentIndex]++;
                                    System.out.println("Congrats! You reached Level "+userLevels[currentIndex]+"!");
                                }

                                while(true){
                                
                                System.out.print("\nPlay again? (yes/no): ");
                                String answer=s.nextLine();
                                
                                if(answer.equalsIgnoreCase("yes")) {
                                    keepPlaying=true;  
                                    break;
                                }else if (answer.equalsIgnoreCase("no")){
                                    keepPlaying=false;
                                    break;
                                }else{
                                    System.out.println("Input is Invalid. Please enter 'yes' or 'no'.");
                                }
                                                          
                            
                            }
                        }
                            }
                        
                        //=========================Custom Category===================
                        else if(gmChoice==2){
                            System.out.println("\n=== Create or Add to Custom Category ===");
                            System.out.print("Enter category name: ");
                            String customCat = s.nextLine();

                            boolean categoryFound = false;
                            int catIndex = -1;

                            // Check if category already exists
                            for(int i=0; i<categoryNames.length; i++){
                                if(categoryNames[i].equalsIgnoreCase(customCat)){
                                    categoryFound = true;
                                    catIndex = i;
                                    break;
                                }
                            }

                            // If not found, create a new category
                            if(!categoryFound){
                                categoryNames = Arrays.copyOf(categoryNames, categoryNames.length + 1);
                                categoryNames[categoryNames.length - 1] = customCat;

                                // Add word structure for new category (3 difficulty levels)
                                String[][] newWordSet = { {}, {}, {} };
                                words = Arrays.copyOf(words, words.length + 1);
                                words[words.length - 1] = newWordSet;

                                String[][] newHintSet = { {}, {}, {} };
                                hints = Arrays.copyOf(hints, hints.length + 1);
                                hints[hints.length - 1] = newHintSet;

                                catIndex = words.length - 1;

                                System.out.println("New category created: " + customCat);
                            }

                            // Add new word
                            System.out.print("Enter difficulty (easy/medium/hard): ");
                            String diff = s.nextLine().toLowerCase();
                            int lvl = diff.equals("easy") ? 0 : diff.equals("medium") ? 1 : 2;

                            System.out.print("Enter new word: ");
                            String newWord = s.nextLine().toLowerCase();

                            System.out.print("Enter hint for this word: ");
                            String newHint = s.nextLine();

                            // Expand words and hints
                            words[catIndex][lvl] = Arrays.copyOf(words[catIndex][lvl], words[catIndex][lvl].length + 1);
                            words[catIndex][lvl][words[catIndex][lvl].length - 1] = newWord;

                            hints[catIndex][lvl] = Arrays.copyOf(hints[catIndex][lvl], hints[catIndex][lvl].length + 1);
                            hints[catIndex][lvl][hints[catIndex][lvl].length - 1] = newHint;

                            System.out.println("Word added successfully!");
                        }


                        
                        // --- View Status ---
                        else if(gmChoice==3){
                            System.out.println("\n--- Account Status ---");
                            System.out.println("Username: "+usernames[currentIndex]);
                            System.out.println("Score: "+userScores[currentIndex]);
                            System.out.println("Level: "+userLevels[currentIndex]);
                        }
                        
                        //============leaderboard============
                        else if(gmChoice==4){
                            System.out.println("\n=== Leaderboard ===");

                            if(userCount == 0){
                                System.out.println("No users yet.");
                                continue;
                            }

                            // --- Copy data for sorting ---
                            String[] sortNames = new String[userCount];
                            int[] sortScores = new int[userCount];
                            int[] sortLevels = new int[userCount];

                            for(int i=0;i<userCount;i++){
                                sortNames[i] = usernames[i];
                                sortScores[i] = userScores[i];
                                sortLevels[i] = userLevels[i];
                            }

                            // --- Bubble sort (score descending) ---
                            for(int i=0;i<userCount-1;i++){
                                for(int j=0;j<userCount-i-1;j++){
                                    if(sortScores[j] < sortScores[j+1]){

                                        // swap scores
                                        int tempS = sortScores[j];
                                        sortScores[j] = sortScores[j+1];
                                        sortScores[j+1] = tempS;

                                        // swap names
                                        String tempN = sortNames[j];
                                        sortNames[j] = sortNames[j+1];
                                        sortNames[j+1] = tempN;

                                        // swap levels
                                        int tempL = sortLevels[j];
                                        sortLevels[j] = sortLevels[j+1];
                                        sortLevels[j+1] = tempL;
                                    }
                                }
                            }

                            // --- Display ranking ---
                            System.out.printf("%-5s %-15s %-10s %-10s\n", "Rank", "Username", "Score", "Level");
                            System.out.println("-----------------------------------------------");

                            for(int i=0;i<userCount;i++){
                                System.out.printf("%-5d %-15s %-10d %-10d\n",
                                    (i+1),
                                    sortNames[i],
                                    sortScores[i],
                                    sortLevels[i]
                                );
                            }
                        }

                        
                        // --- Delete Account ---
                        else if(gmChoice==5){
                            System.out.print("Are you sure to delete account? (yes/no): ");
                            String conf=s.nextLine().trim();
                            
                            if(conf.equalsIgnoreCase("yes")){
                                for(int i=currentIndex;i<userCount-1;i++){
                                    usernames[i]=usernames[i+1];
                                    passwords[i]=passwords[i+1];
                                    userScores[i]=userScores[i+1];
                                    userLevels[i]=userLevels[i+1];
                                }
                                
                                usernames[userCount-1]=null;
                                passwords[userCount-1]=null;
                                userScores[userCount-1]=0;
                                userLevels[userCount-1]=0;
                                userCount--;
                                currentIndex=-1;
                                inGameMenu=false;
                                System.out.println("Account deleted successfully.");
                            } else {
                                System.out.println("Deletion canceled.");
                            }
                        }

                        else if(gmChoice==4){
                            currentIndex=-1;
                            inGameMenu=false;
                        } else{
                            System.out.println("Invalid choice!");
                        }
                    }

                } else {
                    System.out.println("Invalid username or password!");
                }
            }
            
            
            
            
            

            // --- Sign Up ---
            else if(choice==2){
                
                //=============User limitation===========
                if(userCount>=usernames.length){ 
                    System.out.println();
                    System.out.println("User limit reached!"); 
                    continue; 
                }
                
                System.out.print("Enter new username: "); 
                String user=s.nextLine();
                System.out.print("Enter new password: "); 
                String pass=s.nextLine();
                
                usernames[userCount]=user;
                passwords[userCount]=pass;
                userScores[userCount]=0;
                userLevels[userCount]=1;
                userCount++;
                System.out.println("Sign up successful!");
            }

            // --- Display All Users ---
            else if(choice==3){
                
                System.out.println("\n--- All Users ---");
                
                if(userCount==0){ 
                    System.out.println("No users registered yet."); 
                    continue;
                }
           
                for(int i=0;i<userCount;i++){
                    System.out.print((i+1)+". Username: "+usernames[i]+" | Password: ");
                    for(int j=0;j<passwords[i].length();j++) {
                        System.out.print("*");
                    }
                    System.out.println();
                }
            }else{
                System.out.println("Invalid choice!");
            }
        }
    }
}


const locations = {
  "Craig-Lee Hall": {
    address: "520 5th Ave",
    details:
      "Computer Science, Math, Philosophy, and English classrooms and offices, Student Life, and Disability Support Services.",
  },
  "Adams Library": {
    address: "425 Library Rd",
    details:
      "Research desks, quiet study floors, computer labs, tutoring, and the Writing Center.",
  },
  "Gaige Hall": {
    address: "431 Library Rd",
    details:
      "Humanities and social sciences classrooms, lecture halls, and faculty offices.",
  },
  "Clarke Science Building": {
    address: "421 Library Rd",
    details:
      "Chemistry, physics, and physical science classrooms, labs, and faculty offices.",
  },
  "Fogarty Life Sciences Building": {
    address: "422 Library Rd",
    details: "Biology, nursing, and health sciences labs and classrooms.",
  },
  "Horace Mann Hall": {
    address: "346 RI College Rd",
    details: "Feinstein School of Education and Human Development classrooms and offices.",
  },
  "Alger Hall": {
    address: "415 Library Rd",
    details: "School of Business classrooms, computer labs, and faculty offices.",
  },
  "ALEX AND ANI Hall": {
    address: "338 RI College Rd",
    details: "Studio art, graphic design, digital media, and fine arts facilities.",
  },
  "Building 3": {
    address: "739 Cole Rd",
    details: "Financial Aid office, classrooms, and vending area.",
  },
  "Building 4": {
    address: "743 Cole Rd",
    details: "Registrar (registration and transcripts), Bursar (billing), and Student Loan offices.",
  },
  "Building 1": {
    address: "731 Cole Rd",
    details: "IT Help Desk for Wi-Fi, MyRIC login, laptop, and account support.",
  },
  "Building 30": {
    address: "291 Fruit Hill Ave",
    details: "New Student Programs, orientation, and English department offices.",
  },
  "Roberts Hall": {
    address: "330 RI College Rd",
    details: "Admissions, administrative offices, and the main auditorium.",
  },
  "Student Union": {
    address: "352 RI College Rd",
    details: "Campus bookstore, student lounges, club offices, and Chaplain offices.",
  },
  "Donovan Dining Center": {
    address: "350 RI College Rd",
    details: "Main campus dining hall and food court.",
  },
  "Recreation Center": {
    address: "748 Cole Rd",
    details: "Student gym, fitness equipment, indoor track, and intramural courts.",
  },
  "The Murray Center": {
    address: "601 6th Ave",
    details: "Intercollegiate athletics, gymnasium, and physical education facilities.",
  },
  "Nazarian Center for the Performing Arts": {
    address: "115 1st Ave",
    details: "Main theaters, concert halls, and music and theatre rehearsal spaces.",
  },
  "Sweet Hall": { address: "355 RI College Rd", details: "Residence hall." },
  "Thorp Hall": { address: "351 RI College Rd", details: "Residence hall." },
  "Browne Hall": { address: "621 6th Ave", details: "Residence hall." },
  "Penfield Hall": { address: "622 6th Ave", details: "Residence hall." },
  "Willard Hall": { address: "627 6th Ave", details: "Residence hall." },
  "Weber Hall": { address: "631 6th Ave", details: "Residence hall." },
};

const categories = [
  {
    id: "student-services",
    needs: [
      { id: "financial-aid", label: "Financial aid", places: ["Building 3"] },
      {
        id: "registration",
        label: "Registration or transcripts",
        places: ["Building 4"],
      },
      {
        id: "billing",
        label: "Billing or student loans",
        places: ["Building 4"],
      },
      {
        id: "it-help",
        label: "IT, MyRIC, or Wi-Fi help",
        places: ["Building 1"],
      },
      { id: "admissions", label: "Admissions", places: ["Roberts Hall"] },
      {
        id: "disability-support",
        label: "Disability Support Services",
        places: ["Craig-Lee Hall"],
      },
      {
        id: "student-life",
        label: "Student Life, clubs, or student lounges",
        places: ["Craig-Lee Hall", "Student Union"],
      },
      {
        id: "orientation",
        label: "Orientation or New Student Programs",
        places: ["Building 30"],
      },
    ],
  },
  {
    id: "academics",
    needs: [
      {
        id: "library",
        label: "Library, research, tutoring, or writing help",
        places: ["Adams Library"],
      },
      {
        id: "computer-science",
        label: "Computer Science, Math, or Philosophy",
        places: ["Craig-Lee Hall"],
      },
      {
        id: "humanities",
        label: "Humanities or social sciences",
        places: ["Gaige Hall"],
      },
      {
        id: "physical-sciences",
        label: "Chemistry, physics, or physical sciences",
        places: ["Clarke Science Building"],
      },
      {
        id: "life-sciences",
        label: "Biology, nursing, or health sciences",
        places: ["Fogarty Life Sciences Building"],
      },
      {
        id: "education",
        label: "Education and human development",
        places: ["Horace Mann Hall"],
      },
      { id: "business", label: "Business", places: ["Alger Hall"] },
      {
        id: "arts",
        label: "Art, graphic design, or digital media",
        places: ["ALEX AND ANI Hall"],
      },
      {
        id: "english",
        label: "English classes or department offices",
        places: ["Craig-Lee Hall", "Building 30"],
      },
    ],
  },
  {
    id: "campus-life",
    needs: [
      {
        id: "dining",
        label: "Dining or food",
        places: ["Donovan Dining Center"],
      },
      {
        id: "bookstore",
        label: "Bookstore or student clubs",
        places: ["Student Union"],
      },
      {
        id: "fitness",
        label: "Gym, fitness, or recreation",
        places: ["Recreation Center"],
      },
      {
        id: "athletics",
        label: "Intercollegiate athletics",
        places: ["The Murray Center"],
      },
      {
        id: "performing-arts",
        label: "Theater, concerts, or music",
        places: ["Nazarian Center for the Performing Arts"],
      },
      {
        id: "housing",
        label: "Residence halls",
        places: [
          "Sweet Hall",
          "Thorp Hall",
          "Browne Hall",
          "Penfield Hall",
          "Willard Hall",
          "Weber Hall",
        ],
      },
    ],
  },
];

const categorySelect = document.querySelector("#category");
const needSelect = document.querySelector("#need");
const hint = document.querySelector("#hint");
const results = document.querySelector("#results");
const resultHeading = document.querySelector("#resultHeading");
const resultList = document.querySelector("#resultList");

function addOption(select, label, value) {
  const option = document.createElement("option");
  option.value = value;
  option.textContent = label;
  select.append(option);
}

function clearResults(message) {
  results.hidden = true;
  resultList.replaceChildren();
  hint.textContent = message;
  hint.hidden = false;
}

function renderResults(need) {
  resultList.replaceChildren();

  for (const placeName of need.places) {
    const place = locations[placeName];
    if (!place) {
      throw new Error(`Missing campus location data for "${placeName}".`);
    }

    const card = document.createElement("article");
    card.className = "result-card";

    const name = document.createElement("h3");
    name.textContent = placeName;

    const addressLabel = document.createElement("p");
    addressLabel.className = "address-label";
    addressLabel.textContent = "Address";

    const address = document.createElement("p");
    address.className = "address";
    address.textContent = place.address;

    const details = document.createElement("p");
    details.className = "place-details";
    details.textContent = place.details;

    card.append(name, addressLabel, address, details);
    resultList.append(card);
  }

  resultHeading.textContent = `${need.places.length} ${
    need.places.length === 1 ? "place" : "places"
  } for ${need.label}`;
  hint.hidden = true;
  results.hidden = false;
}

categorySelect.addEventListener("change", () => {
  const category = categories.find(
    (item) => item.id === categorySelect.value,
  );
  needSelect.replaceChildren();
  addOption(
    needSelect,
    category ? "Choose what you need..." : "Choose an area first...",
    "",
  );
  needSelect.disabled = !category;
  resultList.replaceChildren();
  results.hidden = true;

  if (!category) {
    clearResults("Choose an area, then select what you need to see matching places.");
    return;
  }

  for (const need of category.needs) {
    addOption(needSelect, need.label, need.id);
  }
  clearResults("Now choose what you need to see matching places.");
});

needSelect.addEventListener("change", () => {
  const category = categories.find(
    (item) => item.id === categorySelect.value,
  );
  const need = category?.needs.find((item) => item.id === needSelect.value);

  if (!need) {
    clearResults("Choose what you need to see matching places.");
    return;
  }

  renderResults(need);
});

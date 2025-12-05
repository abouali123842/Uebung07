package h3;

public class Mensch {
	public int gebJahr, alter;
	public String name;

	public void setName(String name) {
		this.name = name;
	}

	public void setGebjahr(int jahr) {
		this.gebJahr = jahr;
	}

	public void setAlter() {

		this.alter = 2025 - this.gebJahr;
	}
	public String getName() {
		return this.name;
	}
	public int getGebJahr() {
	return this.gebJahr;
	}
	public int getAlter() {
		return this.alter;
	}
}

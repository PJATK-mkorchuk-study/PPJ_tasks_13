public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return this.radius;
    }

    public double getArea() {
        return Math.PI * Math.pow(this.radius, 2);
    }

    public double getPerimetr() {
        return 2 * Math.PI * this.radius;
    }

    @Override
    public String toString() {
        return "radius is: " + this.radius;
    }


    public Square getInscribedSquare() {
        double side = 2 * this.radius;
        return new Square(side);
    }

    public Square getCircumscribedSquare() {
        double side = 2 * this.radius/ Math.sqrt(2.0);
        return new Square(side);
    }

    public static Square[] getSquares(Circle[] arr) {
        if (arr == null) {
            return new Square[0];
        }

        Square[] squares = new Square[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                double area = arr[i].getArea();
                double squareSide = Math.sqrt(area);
                squares[i] = new Square(squareSide);
            } else {
                squares[i] = null;
            }
        }

        return squares;
    }
}

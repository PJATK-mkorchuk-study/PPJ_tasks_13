public class Square {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    public double getSide() {
        return this.side;
    }

    public double getArea() {
        return this.side * this.side;
    }

    public double getPerimeter() {
        return 4 * this.side;
    }

    @Override
    public String toString() {
        return "Square[" + this.side + "]";
    }


    public Circle getInscribedCircle() {
        double radius = this.side / 2;
        return new Circle(radius);
    }

    public Circle getCircumscribedCircle() {
        double radius = this.side * Math.sqrt(2.0) / 2;
        return new Circle(radius);
    }

    public static Circle[] getCircles(Square[] arr) {
        if (arr == null) {
            return new Circle[0];
        }

        Circle[] circles = new Circle[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                double area = arr[i].getArea();
                double squareSide = Math.sqrt(area / Math.PI);
                circles[i] = new Circle(squareSide);
            } else {
                circles[i] = null;
            }
        }

        return circles;
    }

}

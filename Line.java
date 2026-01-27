public class Line
{
	private Point p1;
	private Point p2;

	public Line(Point p1, Point p2)
	{
		this.p1 = p1;
		this.p2 = p2;
	}

	public Point getMidpoint()
	{
		int mPX = (this.p1.getX() + this.p2.getX())/2;
		int mPY = (this.p1.getY() + this.p2.getY())/2;
		Point MidPoint = new Point(mPX, mPY);
		return MidPoint;
	}

	public double computeLength()	
	{
		return Math.sqrt(Math.pow(this.p1.getX() - this.p2.getX(),2) + Math.pow(this.p1.getY() - this.p2.getY(),2));
	}

	public double computeSlope()
	{
		if(this.p1.getX() - this.p2.getX() == 0)
			return 8;
		double slope = (this.p1.getY() - this.p2.getY())/(double)(this.p1.getX() - this.p2.getX());
		return slope;
	}
}
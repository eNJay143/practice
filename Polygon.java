	import java.util.*;

	public class Polygon
	{
		private ArrayList<Point> vertices;

		public Polygon()
		{
			this.vertices = new ArrayList<Point>();
			this.vertices.add(new Point(0,0));
			this.vertices.add(new Point(1,1));
			this.vertices.add(new Point(1,0));
		}

		public Polygon(Point p1, Point p2, Point p3)
		{
			this.vertices = new ArrayList<Point>();
			this.vertices.add(p1);
			this.vertices.add(p2);
			this.vertices.add(p3);
		}

		public double computePerimeter()
		{
			double sum = 0;
			int i;
			ArrayList<Line> lines = new ArrayList<Line>();
			for(i = 0; i < this.vertices.size() - 1; i++)
			{
				lines.add(new Line(this.vertices.get(i),this.vertices.get(i+1)));
				sum += lines.get(i).computeLength();
				
			}

			lines.add(new Line(this.vertices.get(0),this.vertices.get(i)));
			sum += lines.get(i).computeLength();
			//System.out.println(lines.get(i).computeLength());
			return sum;

			/*ArrayList<Line> lines = new ArrayList<Line>();
			for(int i = 0; i < this.vertices.size() - 1; i++)
			{
				lines.add(new Line(this.vertices.get(i),this.vertices.get(i+1)));
				//System.out.println(lines.get(i).computeLength());
			}
			lines.add(new Line(this.vertices.get(0),this.vertices.get(this.vertices.size() - 1)));
			double sum = 0;
			for(Line i: lines)
			{
				sum += i.computeLength();
			}
			return sum;*/
		}

		public double computeArea()
		{
			double sum = 0;
			for(int k = 0; k < this.vertices.size() - 1; k++)
			{
				sum += (this.vertices.get(k).getX()*this.vertices.get(k+1).getY()) - (this.vertices.get(k+1).getX()*this.vertices.get(k).getY());
			}
			sum += this.vertices.get(this.vertices.size()-1).getX()*this.vertices.get(0).getY() - this.vertices.get(0).getX()*this.vertices.get(this.vertices.size()-1).getY();
			//System.out.println("area " + sum);
			return Math.abs(sum/2);
		}

		public void addVertex(Point vertex)
		{
			this.vertices.add(vertex);
		}

		public boolean removeVertex(Point vertex)
		{
			for(Point i: vertices)
			{
				if(i.getX() == vertex.getX() && i.getY() == vertex.getY())
				{
					this.vertices.remove(i);
					return true;
				}
			}
			return false;
		}

		public int getNumberOfSides()
		{
			return this.vertices.size();
		}
		
		public static void main(String[] args)
		{
			Polygon p1 = new Polygon();
			System.out.println(p1.computePerimeter());
			System.out.println(p1.computeArea());
			System.out.println(p1.getNumberOfSides());

			Polygon p = new Polygon(new Point(1,1), new Point(2,2), new Point(-1, -5));
			p.addVertex(new Point(0,0));
			System.out.println(p.computePerimeter());
			System.out.println(p.computeArea());
			System.out.println(p.getNumberOfSides());
			p.removeVertex(new Point(2,2));
			System.out.println("After removing...");
			System.out.println(p.computePerimeter());
			System.out.println(p.computeArea());
			System.out.println(p.getNumberOfSides());

			Polygon p2 = new Polygon();
			p2.addVertex(new Point(10,-1));
			//for(Point i: vertices)
			//	System.out.println("["+i.getX()+","+i.getY()+"]");
			System.out.println(p2.computePerimeter());
			System.out.println(p2.computeArea());
			System.out.println(p2.getNumberOfSides());
		}
	}
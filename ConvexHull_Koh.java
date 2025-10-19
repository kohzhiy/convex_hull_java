package bridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//From Bridges. Updates by Chuck Cusack, June 2024.

// TODO Finish the implementation below where all of the other TODO comments are.
// You should not have to change any of the code in the first 50 or so lines.

public class ConvexHull_Koh {
	static int numQueriedPts = 0;
	private List<Point> cvPoints = new ArrayList<>(); // input points in 2D
	private List<Line> cvLines = new ArrayList<>(); // line segments making up the hull
	private float[] bbox = null;

	ConvexHull_Koh(List<Point> points) {
		bbox = new float[4];
		bbox[0] = bbox[1] = Float.MAX_VALUE;
		bbox[2] = bbox[3] = -Float.MAX_VALUE;
		for (Point p : points) {
			addPoint(p);
		}
	}

	public List<Point> getCVPoints() {
		return cvPoints;
	}

	public List<Line> getCVLineSegments() {
		return cvLines;
	}

	public void addPoint(Point p) {
		cvPoints.add(p);
		// update the bounding box
		bbox[0] = (p.x < bbox[0]) ? (float) p.x : bbox[0];
		bbox[1] = (p.y < bbox[1]) ? (float) p.y : bbox[1];
		bbox[2] = (p.x > bbox[2]) ? (float) p.x : bbox[2];
		bbox[3] = (p.y > bbox[3]) ? (float) p.y : bbox[3];
	}

	public void removeAllPoints() {
		cvPoints.clear();
	}

	public float[] getBoundingBox() {
		return bbox;
	}

	public void removeConvHull() {
		cvLines.clear();
	}

	// -----------------------------------------------------------------------------
	// The helper algorithms.

	/**
	 * Determines whether or not every point in the list points is on the same side
	 * of the line that goes through points pt1 and pt2. Will return false if
	 * pt1==pt2 or there are points on both sides of the line that goes through the
	 * 2 points.
	 * 
	 * @param pt1    The first point on the line segment
	 * @param pt2    The second point on the line segment
	 * @param points The list of points to check against
	 * @return true iff pt1!=pt2 and every point in the list points is on the same
	 *         side of the line that goes through points pt1 and pt2.
	 */
	public boolean isBoundaryLine(Point pt1, Point pt2, List<Point> points) {

		// TODO implement this helper method.
		// See pages 112-113 of Levitin's Introduction to the Design and Analysis of
		// Algorithms for a discussion of how to implement this algorithm.
		
	
		// first, ensure that pt1 != pt2
		if (pt1 != pt2) {
			// if all points are on the same side, 
			// ax + by - c will equal the same sign
			// a = y2 - y1, b = x1 - x2, c = x1y2 - y1x2
			
			// first calculate the values of a, b, and c
			double a = pt2.y - pt1.y;
			double b = pt1.x - pt2.x;
			double c = (pt1.x * pt2.y) - (pt1.y *pt2.x);
			
			// loop through all the points and sub their x and y values
			// into the equation; if there is one point that has a different sign
			// immediately return false. 
			// if all the points are looped through successfully, it means that the
			// points are all on the same side, so return true. 
			
			// have a variable that stores the value of the previous result of 
			// ax + by - c so that it can be compared to the next result
			for (int i = 0; i < points.size() - 1; i++) {
				Point thisPt = points.get(i);
				Point nextPt = points.get(i + 1);
				
				if (pt1 != thisPt && pt2 != thisPt && pt1 != nextPt && pt2 != nextPt)  {
				double current = (a * thisPt.x) + (b * thisPt.y) - c;
				double next = (a * nextPt.x) + (b * nextPt.y) - c;
					// they're not the same sign
					if ((current < 0 && next >0) || (current > 0 && next < 0)) {
						return false;
					}
				}
			}
			// if for looped exited, they're all on the same side so 
			return true;
		} else {
			return false;
		} 
	}

	/**
	 * Return the subset of points that lie to the left of the vector (pt1,pt2)
	 * 
	 * @param pt1    The first point on the line segment
	 * @param pt2    The second point on the line segment
	 * @param points The list of points to check against
	 * @return A subset of points that are on the left of the vector (pt1,pt2)
	 */
	public List<Point> getPointsToLeft(Point pt1, Point pt2, List<Point> points) {
		List<Point> left = new ArrayList<Point>();

		// TODO Implement this helper method that adds to left the points to the
		// left of the line segment.
		//
		// See page 197 of Levitin's Introduction to the Design and Analysis of
		// Algorithms for a discussion of how to implement this algorithm.
		
		// x1y2 + x3y1 + x2y3 - x3y2 - x2y1 - x1y3 > 0 iff q3(x3, y3) is to
		// the left of the line q1q2
		double x1 = pt1.x;
		double y1 = pt1.y;
		double x2 = pt2.x;
		double y2 = pt2.y;
		
		// loop to sub each point's x and y into the equation
		for (int i = 0; i < points.size(); i++) {
			Point pt3 = points.get(i);
			
			// if this point isn't pt1 or pt2
			if (pt3 != pt1 && pt3 != pt2) {
				double x3 = pt3.x;
				double y3 = pt3.y;
				
				// if the result of the equation is positive, then pt3 lies to the 
				// left 
				if ((x1*y2) + (x3*y1) + (x2*y3) - (x3*y2) - (x2*y1) - (x1*y3) > 0) {
					left.add(pt3);
				}
			}
		}
		return left;
	}

	/**
	 * Return the point that is furthest away from the line segment (pt1,pt2)
	 * 
	 * @param pt1    The first point on the line segment
	 * @param pt2    The second point on the line segment
	 * @param points The list of points to check against
	 * @return the point that is furthest away from the line segment (pt1,pt2)
	 */
	public Point getFurthestAway(Point pt1, Point pt2, List<Point> points) {

		// TODO Implement this helper method that returns the point that is furthest
		// from the line segment. Should use similar code to getPointsToLeft.
		// but don't forget to take into account that the caclulation you do might
		// be negative!
		//
		// See page 197 of Levitin's Introduction to the Design and Analysis of
		// Algorithms for a discussion of how to implement this algorithm.
		double x1 = pt1.x;
		double y1 = pt1.y;
		double x2 = pt2.x;
		double y2 = pt2.y;
		
		// assign random value so the code compiles	
		Point furthestPt = pt1;
		
		double furthest = 0;
		// loop to sub each point's x and y into the equation
		for (int i = 0; i < points.size(); i++) {
			Point pt3 = points.get(i);
			
			// if this point isn't pt1 or pt2
			if (pt3 != pt1 && pt3 != pt2) {
				double x3 = pt3.x;
				double y3 = pt3.y;
				
				// absolute it so that only the magnitudes are compared
				double distance = Math.abs(
						(x1*y2) + (x3*y1) + (x2*y3) - (x3*y2) - (x2*y1) - (x1*y3)
						);
				
				// check this with furthest
				if (distance > furthest) {
					furthest = distance;
					furthestPt = pt3;
				}
			}
		}
		return furthestPt; // So it compiles. TODO: replace with sensible code.
	}

	// -----------------------------------------------------------------------------
	// The main algorithms.

	/**
	 * Given the set of points in cvPoints, determine the convex hull of the points
	 * using a brute force algorithm.
	 * 
	 * @return The line segments in the convex hull.
	 */
	public List<Line> getConvexHullBruteForce() {
		cvLines.clear(); // start fresh.

		// TODO Implement the brute force algorithm for convex hull.
		// See pages 109-113 of Levitin's Introduction to the Design and Analysis of
		// Algorithms for a discussion of how to implement this algorithm.
		
		// loop to compare every point to each other and calls the isBoundaryLine 
		// method. if method returns true, then add the line into cvLines
		for (int i = 0; i < cvPoints.size(); i++) {
			for (int j = 0; j < cvPoints.size(); j++) {
				Point pt1 = cvPoints.get(i);
				Point pt2 = cvPoints.get(j);
				
				if(isBoundaryLine(pt1, pt2, cvPoints)) {
					Line newLine = new Line(pt1, pt2);
					cvLines.add(newLine);
				}
			}
		}

		return cvLines;
	}

	/**
	 * Given the set of points in cvPoints, determine the convex hull of the points
	 * using a divide-and-conquer algorithm.
	 * 
	 * 
	 * @return The line segments in the convex hull.
	 */
	public List<Line> getConvexHullDivideAndConquer() {
		cvLines.clear(); // start fresh.

		// TODO Implement the divide and conquer algorithm
		// This part needs to:
		// 1) Sort the points according to the description in the book
		// (Hint: The Point class implements compareTo so a call to
		// Collections.sort should get the job done).
		// 2) Determine the extreme left and right points p1 and pn.
		// 3) Determine the points in the upper and lower parts based on the dividing
		// line (p1,pn)
		// 4) Call quickHull on the two halves. Note that the order of the two points
		// passed to quickHull matters!
		// 5) Assemble the lines based on the points returned by the two calls to
		// quickHull and place them in cvLines.
		
		// sort the points according to x values
		Collections.sort(cvPoints);
		
		// get the extreme points
		
		Point p1 = cvPoints.get(0);
		Point pn = cvPoints.get(cvPoints.size() - 1);
		
		// draw the line between p1 and pn and get all the points on the left
		List<Point> upperPoints = getPointsToLeft(p1, pn, cvPoints);
		List<Point> lowerPoints = new ArrayList<>();
		
		// add points to the right to lowerPoints
		for (int i = 0; i < cvPoints.size(); i++) {
			if (!upperPoints.contains(cvPoints.get(i))) {
				lowerPoints.add(cvPoints.get(i));
			}
		}
		
		List<Point> upper = quickHull(p1, pn, upperPoints);
		List<Point> lower = quickHull(p1, pn, lowerPoints);	
		
		for (int i = 0; i < upper.size() - 1; i++) {
			cvLines.add(new Line(upper.get(i), upper.get(i + 1)));
		}
		for (int i = 0; i < lower.size() - 1; i++) {
			cvLines.add(new Line(lower.get(i), lower.get(i + 1)));
		}
		
		return cvLines;
	}

	/**
	 * Compute the points of the convex hull of this half (or part) of the convex
	 * hull. It is assumed points are all to the left of the line segment (pt1,pt2).
	 * The convex hull of this then will clearly include the line segment (pt2,pt1).
	 * The rest of the hull will be (pt1,pta), (pta,ptb), ...(pty,ptz),(ptz,pt2). In
	 * this case, the method should return (pt1,pta,ptb,...pty,ptz,pt2), in that
	 * order.
	 * 
	 * If you find it makes more sense, you can change this method and calls to it
	 * so it returns the line segments instead.
	 * 
	 * @param pt1    The first point on the line segment
	 * @param pt2    The second point on the line segment
	 * @param points The list of points to the left of the segment
	 * @return The points in the convex hull from pt1 to pt2 in order.
	 */
	public List<Point> quickHull(Point pt1, Point pt2, List<Point> points) {

		// TODO: Implement the recursive part of the quickHull algorithm.
		// See pages 195-197 of Levitin's Introduction to the Design and Analysis
		// of Algorithms for a discussion of how to implement this algorithm.
		// Don't forget the base case!
		// This method is surprisingly straightforward to implement. Don't
		// over think it.
		
		// base case
		if (points.isEmpty()) {
			List<Point> hull = new ArrayList<>();
			hull.add(pt1);
			hull.add(pt2);
			return (hull);
		} 
		
		Point pMax = getFurthestAway(pt1, pt2, points);

		List<Point> hull = new ArrayList<>();
		hull.addAll(quickHull(pt1, pMax, getPointsToLeft(pt1, pMax, points)));
		hull.add(pMax);
		hull.addAll(quickHull(pMax, pt2, getPointsToLeft(pMax, pt2, points)));
		return hull; 
	}  
}  
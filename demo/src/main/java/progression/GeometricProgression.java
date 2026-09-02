package progression;

public class GeometricProgression extends ArithmeticProgression
{
    public GeometricProgression(long start, long step)
    {
        super(start, step);
    }

    public GeometricProgression() {}

    @Override
    protected void advance()
    {
        current *= step;
    }
}

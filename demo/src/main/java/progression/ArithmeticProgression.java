package progression;

public class ArithmeticProgression extends Progression
{
    protected long step;

    public ArithmeticProgression(long start, long step)
    {
        super(start);
        this.step = step;
    }

    public ArithmeticProgression()
    {
        this(1,1);
    }

    @Override
    protected void advance() {
        current += step;
    }
}


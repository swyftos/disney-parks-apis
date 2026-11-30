package hk0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AUDIO_RECORDER_START_DELAY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yb {
    private static final /* synthetic */ yb[] $VALUES;
    public static final yb AUDIO_RECORDER_START_DELAY;
    public static final yb RECORDING_DURATION;
    private final xa endEvent;
    private final xa startEvent;

    static {
        xa xaVar = xa.SIGNAL_TO_START;
        yb ybVar = new yb("AUDIO_RECORDER_START_DELAY", 0, xaVar, xa.STARTED);
        AUDIO_RECORDER_START_DELAY = ybVar;
        yb ybVar2 = new yb("RECORDING_DURATION", 1, xaVar, xa.STOPPED);
        RECORDING_DURATION = ybVar2;
        $VALUES = new yb[]{ybVar, ybVar2};
    }

    public yb(String str, int i, xa xaVar, xa xaVar2) {
        super(str, i);
        this.startEvent = xaVar;
        this.endEvent = xaVar2;
    }

    public static yb valueOf(String str) {
        return (yb) Enum.valueOf(yb.class, str);
    }

    public static yb[] values() {
        return (yb[]) $VALUES.clone();
    }

    public final xa a() {
        return this.endEvent;
    }

    public final xa b() {
        return this.startEvent;
    }
}

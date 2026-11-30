package hk0;

import java.util.Arrays;
import java.util.Collection;
import kotlin.collections.CollectionsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RECORDING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z {
    private static final /* synthetic */ z[] $VALUES;
    public static final z BLOOPS_GENERATION_ADVANCED;
    public static final z BLOOPS_GENERATION_BASIC;
    public static final z PLAYING;
    public static final z RECORDING;
    public static final z SEQUENTIAL_VIDEO_STREAM;
    public static final z THUMBNAIL_GENERATION;
    public static final z TRANSCODING;
    public static final z UNKNOWN;
    public static final z WARMUP;
    private final fc priority;
    private final Collection<z> whitelistedUseCases;

    static {
        fc fcVar = fc.HIGH;
        z zVar = new z("RECORDING", 0, fcVar);
        RECORDING = zVar;
        z zVar2 = new z("PLAYING", 1, fcVar);
        PLAYING = zVar2;
        fc fcVar2 = fc.MID;
        z zVar3 = new z("SEQUENTIAL_VIDEO_STREAM", 2, fcVar2);
        SEQUENTIAL_VIDEO_STREAM = zVar3;
        z zVar4 = new z("TRANSCODING", 3, fcVar2);
        TRANSCODING = zVar4;
        z zVar5 = new z("THUMBNAIL_GENERATION", 4, fcVar2);
        THUMBNAIL_GENERATION = zVar5;
        fc fcVar3 = fc.LOW;
        z zVar6 = new z("BLOOPS_GENERATION_BASIC", 5, fcVar3, zVar2);
        BLOOPS_GENERATION_BASIC = zVar6;
        z zVar7 = new z("BLOOPS_GENERATION_ADVANCED", 6, fcVar3, zVar, zVar2, zVar5);
        BLOOPS_GENERATION_ADVANCED = zVar7;
        z zVar8 = new z("WARMUP", 7, fcVar3);
        WARMUP = zVar8;
        z zVar9 = new z("UNKNOWN", 8, fcVar3);
        UNKNOWN = zVar9;
        $VALUES = new z[]{zVar, zVar2, zVar3, zVar4, zVar5, zVar6, zVar7, zVar8, zVar9};
    }

    public z(String str, int i, fc fcVar) {
        super(str, i);
        this.priority = fcVar;
        this.whitelistedUseCases = null;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }

    public z(String str, int i, fc fcVar, z... zVarArr) {
        super(str, i);
        fc fcVar2 = fc.LOW;
        this.priority = fcVar;
        this.whitelistedUseCases = CollectionsKt.listOf(Arrays.copyOf(zVarArr, zVarArr.length));
    }
}

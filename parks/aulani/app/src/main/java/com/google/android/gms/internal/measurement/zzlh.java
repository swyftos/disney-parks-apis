package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzi' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class zzlh {
    public static final zzlh zza;
    public static final zzlh zzb;
    public static final zzlh zzc;
    public static final zzlh zzd;
    public static final zzlh zze;
    public static final zzlh zzf;
    public static final zzlh zzg;
    public static final zzlh zzh;
    public static final zzlh zzi;
    public static final zzlh zzj;
    public static final zzlh zzk;
    public static final zzlh zzl;
    public static final zzlh zzm;
    public static final zzlh zzn;
    public static final zzlh zzo;
    public static final zzlh zzp;
    public static final zzlh zzq;
    public static final zzlh zzr;
    private static final /* synthetic */ zzlh[] zzu;
    private final zzlo zzs;
    private final int zzt;

    public static zzlh[] values() {
        return (zzlh[]) zzu.clone();
    }

    private zzlh(String str, int i, zzlo zzloVar, int i2) {
        super(str, i);
        this.zzs = zzloVar;
        this.zzt = i2;
    }

    public final zzlo zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzlh(String str, int i, zzlo zzloVar, int i2, zzli zzliVar) {
        this(str, i, zzloVar, i2);
    }

    static {
        zzlh zzlhVar = new zzlh("DOUBLE", 0, zzlo.DOUBLE, 1);
        zza = zzlhVar;
        zzlh zzlhVar2 = new zzlh("FLOAT", 1, zzlo.FLOAT, 5);
        zzb = zzlhVar2;
        final int i = 2;
        zzlh zzlhVar3 = new zzlh("INT64", 2, zzlo.LONG, 0);
        zzc = zzlhVar3;
        final int i2 = 3;
        zzlh zzlhVar4 = new zzlh("UINT64", 3, zzlo.LONG, 0);
        zzd = zzlhVar4;
        zzlh zzlhVar5 = new zzlh("INT32", 4, zzlo.INT, 0);
        zze = zzlhVar5;
        zzlh zzlhVar6 = new zzlh("FIXED64", 5, zzlo.LONG, 1);
        zzf = zzlhVar6;
        zzlh zzlhVar7 = new zzlh("FIXED32", 6, zzlo.INT, 5);
        zzg = zzlhVar7;
        zzlh zzlhVar8 = new zzlh("BOOL", 7, zzlo.BOOLEAN, 0);
        zzh = zzlhVar8;
        final zzlo zzloVar = zzlo.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzlh zzlhVar9 = new zzlh(str, i3, zzloVar, i) { // from class: com.google.android.gms.internal.measurement.zzlk
            {
                int i4 = 2;
                zzli zzliVar = null;
                int i5 = 8;
            }
        };
        zzi = zzlhVar9;
        final zzlo zzloVar2 = zzlo.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzlh zzlhVar10 = new zzlh(str2, i4, zzloVar2, i2) { // from class: com.google.android.gms.internal.measurement.zzlj
            {
                int i5 = 3;
                zzli zzliVar = null;
                int i6 = 9;
            }
        };
        zzj = zzlhVar10;
        final zzlo zzloVar3 = zzlo.MESSAGE;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        zzlh zzlhVar11 = new zzlh(str3, i5, zzloVar3, i) { // from class: com.google.android.gms.internal.measurement.zzlm
            {
                int i6 = 2;
                zzli zzliVar = null;
                int i7 = 10;
            }
        };
        zzk = zzlhVar11;
        final zzlo zzloVar4 = zzlo.BYTE_STRING;
        final String str4 = "BYTES";
        final int i6 = 11;
        zzlh zzlhVar12 = new zzlh(str4, i6, zzloVar4, i) { // from class: com.google.android.gms.internal.measurement.zzll
            {
                int i7 = 2;
                zzli zzliVar = null;
                int i8 = 11;
            }
        };
        zzl = zzlhVar12;
        zzlh zzlhVar13 = new zzlh("UINT32", 12, zzlo.INT, 0);
        zzm = zzlhVar13;
        zzlh zzlhVar14 = new zzlh("ENUM", 13, zzlo.ENUM, 0);
        zzn = zzlhVar14;
        zzlh zzlhVar15 = new zzlh("SFIXED32", 14, zzlo.INT, 5);
        zzo = zzlhVar15;
        zzlh zzlhVar16 = new zzlh("SFIXED64", 15, zzlo.LONG, 1);
        zzp = zzlhVar16;
        zzlh zzlhVar17 = new zzlh("SINT32", 16, zzlo.INT, 0);
        zzq = zzlhVar17;
        zzlh zzlhVar18 = new zzlh("SINT64", 17, zzlo.LONG, 0);
        zzr = zzlhVar18;
        zzu = new zzlh[]{zzlhVar, zzlhVar2, zzlhVar3, zzlhVar4, zzlhVar5, zzlhVar6, zzlhVar7, zzlhVar8, zzlhVar9, zzlhVar10, zzlhVar11, zzlhVar12, zzlhVar13, zzlhVar14, zzlhVar15, zzlhVar16, zzlhVar17, zzlhVar18};
    }
}

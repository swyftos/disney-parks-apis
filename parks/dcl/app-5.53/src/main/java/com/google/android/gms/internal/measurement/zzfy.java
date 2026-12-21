package com.google.android.gms.internal.measurement;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzfy {
    public static final zzfy zza;
    public static final zzfy zzb;
    public static final zzfy zzc;
    public static final zzfy zzd;
    public static final zzfy zze;
    public static final zzfy zzf;
    public static final zzfy zzg;
    public static final zzfy zzh;
    public static final zzfy zzi;
    public static final zzfy zzj;
    private static final /* synthetic */ zzfy[] zzn;
    private final Class<?> zzk;
    private final Class<?> zzl;
    private final Object zzm;

    public static zzfy[] values() {
        return (zzfy[]) zzn.clone();
    }

    private zzfy(String str, int i, Class cls, Class cls2, Object obj) {
        super(str, i);
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public final Class<?> zza() {
        return this.zzl;
    }

    static {
        zzfy zzfyVar = new zzfy("VOID", 0, Void.class, Void.class, null);
        zza = zzfyVar;
        Class cls = Integer.TYPE;
        zzfy zzfyVar2 = new zzfy("INT", 1, cls, Integer.class, 0);
        zzb = zzfyVar2;
        zzfy zzfyVar3 = new zzfy("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzfyVar3;
        zzfy zzfyVar4 = new zzfy("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzfyVar4;
        zzfy zzfyVar5 = new zzfy("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(FolioConstants.AMOUNT_ZERO));
        zze = zzfyVar5;
        zzfy zzfyVar6 = new zzfy("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzfyVar6;
        zzfy zzfyVar7 = new zzfy("STRING", 6, String.class, String.class, "");
        zzg = zzfyVar7;
        zzfy zzfyVar8 = new zzfy("BYTE_STRING", 7, zzeg.class, zzeg.class, zzeg.zza);
        zzh = zzfyVar8;
        zzfy zzfyVar9 = new zzfy("ENUM", 8, cls, Integer.class, null);
        zzi = zzfyVar9;
        zzfy zzfyVar10 = new zzfy("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzfyVar10;
        zzn = new zzfy[]{zzfyVar, zzfyVar2, zzfyVar3, zzfyVar4, zzfyVar5, zzfyVar6, zzfyVar7, zzfyVar8, zzfyVar9, zzfyVar10};
    }
}

package p000;

import com.assaabloy.mobilekeys.api.ble.OpeningType;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϏκκϏϏϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public enum EnumC0302 {
    f960042F042F042F(null),
    f956042F042F042F042F(null),
    f958042F042F042F042F(OpeningType.PROXIMITY),
    f954042F042F042F042F042F(OpeningType.PROXIMITY_ENHANCED),
    f961042F(OpeningType.MOTION),
    f957042F042F(OpeningType.SEAMLESS),
    f959042F042F(OpeningType.APPLICATION_SPECIFIC);


    /* JADX INFO: renamed from: ЯЯЯ042FЯЯ042F, reason: contains not printable characters */
    private final OpeningType f962042F042F;

    EnumC0302(OpeningType openingType) {
        this.f962042F042F = openingType;
    }

    /* JADX INFO: renamed from: ѕ04550455045504550455ѕ, reason: contains not printable characters */
    public static EnumC0302 m119904550455045504550455(OpeningType openingType) {
        for (EnumC0302 enumC0302 : values()) {
            if (openingType == enumC0302.f962042F042F) {
                return enumC0302;
            }
        }
        throw new EnumConstantNotPresentException(EnumC0302.class, openingType.name());
    }
}

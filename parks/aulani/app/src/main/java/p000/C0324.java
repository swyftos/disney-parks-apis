package p000;

import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκκκϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0324 {

    /* JADX INFO: renamed from: ѹ04790479ѹ0479ѹ0479, reason: contains not printable characters */
    private final OpeningResult f10540479047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹ04790479ѹ0479, reason: contains not printable characters */
    private final OpeningStatus f10550479047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹѹ0479ѹ0479, reason: contains not printable characters */
    private final EnumC0325 f1056047904790479;

    /* JADX INFO: renamed from: ѹѹ0479ѹ0479ѹ0479, reason: contains not printable characters */
    private final Reader f1057047904790479;

    /* JADX INFO: renamed from: ѹѹѹ04790479ѹ0479, reason: contains not printable characters */
    private final OpeningType f1058047904790479;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκκκϐϐ$κκϐκκϐϐ, reason: contains not printable characters */
    public enum EnumC0325 {
        f10610479047904790479,
        f105904790479047904790479,
        f106204790479
    }

    private C0324(EnumC0325 enumC0325, Reader reader, OpeningType openingType, OpeningStatus openingStatus, OpeningResult openingResult) {
        this.f1056047904790479 = enumC0325;
        this.f1057047904790479 = reader;
        this.f10540479047904790479 = openingResult;
        this.f1058047904790479 = openingType;
        this.f10550479047904790479 = openingStatus;
    }

    /* JADX INFO: renamed from: Н041D041D041DН041D041D, reason: contains not printable characters */
    public static C0324 m1245041D041D041D041D041D(Reader reader, OpeningType openingType, OpeningStatus openingStatus) {
        return new C0324(EnumC0325.f106204790479, reader, openingType, openingStatus, null);
    }

    /* JADX INFO: renamed from: НН041D041DН041D041D, reason: contains not printable characters */
    public static C0324 m1246041D041D041D041D(Reader reader, OpeningResult openingResult) {
        return new C0324(EnumC0325.f105904790479047904790479, reader, null, null, openingResult);
    }

    /* JADX INFO: renamed from: НННН041D041D041D, reason: contains not printable characters */
    public static C0324 m1247041D041D041D(Reader reader, OpeningType openingType) {
        return new C0324(EnumC0325.f10610479047904790479, reader, openingType, null, null);
    }

    /* JADX INFO: renamed from: Н041D041DН041D041D041D, reason: contains not printable characters */
    public OpeningStatus m1248041D041D041D041D041D() {
        return this.f10550479047904790479;
    }

    /* JADX INFO: renamed from: Н041DН041D041D041D041D, reason: contains not printable characters */
    public Reader m1249041D041D041D041D041D() {
        return this.f1057047904790479;
    }

    /* JADX INFO: renamed from: Н041DНН041D041D041D, reason: contains not printable characters */
    public EnumC0325 m1250041D041D041D041D() {
        return this.f1056047904790479;
    }

    /* JADX INFO: renamed from: НН041DН041D041D041D, reason: contains not printable characters */
    public OpeningResult m1251041D041D041D041D() {
        return this.f10540479047904790479;
    }

    /* JADX INFO: renamed from: ННН041D041D041D041D, reason: contains not printable characters */
    public OpeningType m1252041D041D041D041D() {
        return this.f1058047904790479;
    }
}

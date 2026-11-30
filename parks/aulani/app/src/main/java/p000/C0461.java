package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕϕψψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0461 {

    /* JADX INFO: renamed from: Ѹ0478ѸѸ0478ѸѸ, reason: contains not printable characters */
    private final List<C0445> f212204780478;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕϕψψψ$ψϕϕϕψψψ, reason: contains not printable characters */
    public enum EnumC0462 {
        CRYPTOGRAM(C0444.f1670040C040C),
        LENGTH_EXPECTED(C0444.f1678040C040C),
        MAC(C0444.f1638040C040C040C),
        STATUS_WORD(C0444.f1646040C040C040C),
        ALGORITHM_INFO(C0444.f1650040C040C040C);


        /* JADX INFO: renamed from: ѸѸѸѸѸ0478Ѹ, reason: contains not printable characters */
        private final byte f21290478;

        EnumC0462(byte b) {
            this.f21290478 = b;
        }

        /* JADX INFO: renamed from: о043E043E043Eооо, reason: contains not printable characters */
        public static EnumC0462 m1713043E043E043E(byte b) {
            for (EnumC0462 enumC0462 : values()) {
                if (enumC0462.f21290478 == b) {
                    return enumC0462;
                }
            }
            throw new EnumConstantNotPresentException(EnumC0462.class, HexUtils.toHex(b));
        }

        /* JADX INFO: renamed from: оооо043Eоо, reason: contains not printable characters */
        public byte m1715043E() {
            return this.f21290478;
        }
    }

    public C0461(List<C0445> list) {
        ArrayList arrayList = new ArrayList();
        this.f212204780478 = arrayList;
        arrayList.addAll(list);
    }

    public C0461(C0445... c0445Arr) {
        this((List<C0445>) Arrays.asList(c0445Arr));
    }

    /* JADX INFO: renamed from: о043Eо043E043Eоо, reason: contains not printable characters */
    public static C0461 m1706043E043E043E(byte[] bArr) {
        return new C0461(m1707043E043E043E(bArr));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: оо043E043E043Eоо, reason: contains not printable characters */
    private static List<C0445> m1707043E043E043E(byte[] bArr) throws SeosException {
        ArrayList arrayList = new ArrayList();
        SeosInputStream seosInputStream = new SeosInputStream(bArr);
        while (true) {
            try {
                SeosObject object = seosInputStream.readObject();
                if (object == null) {
                    return arrayList;
                }
                m1708043E043E(arrayList, object);
            } catch (IOException e) {
                throw new SeosException(GeneratedOutlineSupport.outline1("Failed to read tag list from stream, data: ").append(HexUtils.toHex(bArr)).toString(), e);
            }
        }
    }

    /* JADX INFO: renamed from: оо043Eо043Eоо, reason: contains not printable characters */
    private static void m1708043E043E(List<C0445> list, SeosObject seosObject) {
        try {
            list.add(new C0445(EnumC0462.m1713043E043E043E((byte) seosObject.seosTag().tag()), seosObject.seosData()));
        } catch (EnumConstantNotPresentException unused) {
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Iterator<C0445> it = this.f212204780478.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: о043E043E043E043Eоо, reason: contains not printable characters */
    public byte[] m1709043E043E043E043E() {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        Iterator<C0445> it = this.f212204780478.iterator();
        while (it.hasNext()) {
            fluentOutputStream.write(it.next().m1637043E043E043E());
        }
        return fluentOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: о043E043Eо043Eоо, reason: contains not printable characters */
    public void m1710043E043E043E(C0445 c0445) {
        this.f212204780478.add(c0445);
    }

    /* JADX INFO: renamed from: ооо043E043Eоо, reason: contains not printable characters */
    public C0445 m1711043E043E(EnumC0462 enumC0462) {
        for (C0445 c0445 : this.f212204780478) {
            if (c0445.m1638043E043E() == enumC0462) {
                return c0445;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ооооо043Eо, reason: contains not printable characters */
    public byte[] m1712043E() {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        for (C0445 c0445 : this.f212204780478) {
            if (c0445.m1638043E043E() != EnumC0462.MAC) {
                fluentOutputStream.write(c0445.m1637043E043E043E());
            }
        }
        return fluentOutputStream.toByteArray();
    }
}

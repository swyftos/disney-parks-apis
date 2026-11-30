package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήςςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0110 extends AbstractC0448 {

    /* JADX INFO: renamed from: чч04470447ч04470447, reason: contains not printable characters */
    private static final int f4660447044704470447 = 4;

    /* JADX INFO: renamed from: ччч04470447ч0447, reason: contains not printable characters */
    public static final SeosTag f468044704470447 = new SeosTag(124);

    /* JADX INFO: renamed from: ч0447ч04470447ч0447, reason: contains not printable characters */
    public static final SeosTag f4620447044704470447 = new SeosTag(128);

    /* JADX INFO: renamed from: чч044704470447ч0447, reason: contains not printable characters */
    public static final SeosTag f4650447044704470447 = new SeosTag(129);

    /* JADX INFO: renamed from: ч0447044704470447ч0447, reason: contains not printable characters */
    public static final SeosTag f46004470447044704470447 = new SeosTag(130);

    /* JADX INFO: renamed from: ччччч04470447, reason: contains not printable characters */
    public static final SeosTag f47004470447 = new SeosTag(224);

    /* JADX INFO: renamed from: ч0447ччч04470447, reason: contains not printable characters */
    public static final SeosTag f464044704470447 = new SeosTag(128);

    /* JADX INFO: renamed from: чч0447чч04470447, reason: contains not printable characters */
    public static final SeosTag f467044704470447 = new SeosTag(129);

    /* JADX INFO: renamed from: ч04470447чч04470447, reason: contains not printable characters */
    public static final SeosTag f4610447044704470447 = new SeosTag(130);

    /* JADX INFO: renamed from: ччч0447ч04470447, reason: contains not printable characters */
    public static final SeosTag f469044704470447 = new SeosTag(131);

    /* JADX INFO: renamed from: ч0447ч0447ч04470447, reason: contains not printable characters */
    public static final SeosTag f4630447044704470447 = new SeosTag(144);

    public C0110(SeosTag seosTag) {
        this(seosTag, new byte[0]);
    }

    public C0110(SeosTag seosTag, byte[] bArr) {
        super(seosTag, bArr);
    }

    public C0110(List<AbstractC0448.C0449> list) {
        super(list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: Ѽ047CѼ047C047CѼ047C, reason: contains not printable characters */
    public static C0110 m720047C047C047C047C(byte[] bArr) throws SeosException {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("Data too short, expected at least 4 bytes");
        }
        if (bArr[0] != ((byte) f468044704470447.tag())) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline1("Expected authentication template (7c...), start: ").append((int) bArr[0]).toString());
        }
        try {
            SeosInputStream seosInputStream = new SeosInputStream(new SeosInputStream(bArr).readObject().seosData());
            SeosObject object = seosInputStream.readObject();
            ArrayList arrayList = new ArrayList();
            if (object.seosTag().tag() == f47004470447.tag()) {
                arrayList.addAll(m721047C047C047C(object.seosData()));
            }
            while (object != null) {
                arrayList.add(new AbstractC0448.C0449(object.seosTag(), object.seosData()));
                object = seosInputStream.readObject();
            }
            return new C0110(arrayList);
        } catch (IOException e) {
            throw new SeosException("Failed to parse authentication template", e);
        }
    }

    /* JADX INFO: renamed from: ѼѼѼ047C047CѼ047C, reason: contains not printable characters */
    private static List<AbstractC0448.C0449> m721047C047C047C(byte[] bArr) throws IOException {
        ArrayList arrayList = new ArrayList();
        SeosInputStream seosInputStream = new SeosInputStream(bArr);
        while (true) {
            SeosObject object = seosInputStream.readObject();
            if (object == null) {
                return arrayList;
            }
            arrayList.add(new AbstractC0448.C0449(object.seosTag(), object.seosData()));
        }
    }

    /* JADX INFO: renamed from: ѼѼ047C047C047CѼ047C, reason: contains not printable characters */
    public byte[] m722047C047C047C047C() {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        for (Map.Entry<SeosTag, byte[]> entry : this.f207804780478.entrySet()) {
            fluentOutputStream.write(entry.getKey().toBytes()).writeLength(entry.getValue().length).write(entry.getValue());
        }
        byte[] byteArray = fluentOutputStream.toByteArray();
        return new FluentOutputStream().write(f468044704470447.toBytes()).writeLength(byteArray.length).write(byteArray).toByteArray();
    }
}

package p000;

import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψψψψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0469 extends AbstractC0448 {

    /* JADX INFO: renamed from: ч0447ч0447044704470447, reason: contains not printable characters */
    public static final SeosTag f219804470447044704470447 = new SeosTag(32585);

    /* JADX INFO: renamed from: чч04470447044704470447, reason: contains not printable characters */
    public static final SeosTag f219904470447044704470447 = new SeosTag(6);

    /* JADX INFO: renamed from: Ѹ0478ѸѸѸѸѸ, reason: contains not printable characters */
    public static final SeosTag f22000478 = new SeosTag(134);

    public C0469(List<AbstractC0448.C0449> list) {
        super(list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: Ѽ047CѼ047C047C047C047C, reason: contains not printable characters */
    public static C0469 m1814047C047C047C047C047C(byte[] bArr) throws SeosException {
        byte[] bytes = f219804470447044704470447.toBytes();
        if (bArr.length < 2 || bArr[0] != bytes[0] || bArr[1] != bytes[1]) {
            throw new IllegalArgumentException("Expected response template (7F49...)");
        }
        try {
            SeosInputStream seosInputStream = new SeosInputStream(new SeosInputStream(bArr).readObject().seosData());
            ArrayList arrayList = new ArrayList();
            for (SeosObject object = seosInputStream.readObject(); object != null; object = seosInputStream.readObject()) {
                arrayList.add(new AbstractC0448.C0449(object.seosTag(), object.seosData()));
            }
            return new C0469(arrayList);
        } catch (IOException e) {
            throw new SeosException("Failed to parse response template", e);
        }
    }
}

package p000;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήςής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u001c\n\u0000\u001aJ\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00052 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007\u001a<\u0010\n\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000f2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¨\u0006\u0010"}, d2 = {"getSha256HashForProperties", "", "K", "V", "map", "", "transform", "Lkotlin/Function1;", "", "", "joinToString", "T", "separator", "", "iterable", "", "common-utils"}, k = 2, mv = {1, 1, 16})
public final class C0107 {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήςής$ήήήςςής, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010&\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "K", "V", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0108<K, V> extends Lambda implements Function1<Map.Entry<? extends K, ? extends V>, byte[]> {

        /* JADX INFO: renamed from: чч0447044704470447ч, reason: contains not printable characters */
        public static final C0108 f4580447044704470447 = new C0108();

        public C0108() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        /* JADX INFO: renamed from: Ъ042AЪЪ042A042A042A, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final byte[] invoke(Map.Entry<? extends K, ? extends V> entry) throws TypeCastException {
            Intrinsics.checkParameterIsNotNull(entry, C0441.m1559040F040F040F("_k", (char) (C0421.m1523046D046D046D046D() ^ (-2116079870)), (char) (C0420.m1522046D046D() ^ 831682825)));
            String string = new StringBuilder().append(entry.getKey()).append('=').append(entry.getValue()).toString();
            Charset charset = Charsets.UTF_8;
            if (string == null) {
                throw new TypeCastException(C0441.m1557040F040F040F040F("\u0002\b}|/qnzyy}(ik%gduu sm\u001djjh&flba\u0014gkaU\u000fXNbL\u0018UIUM\u00137WTJNF", (char) (C0419.m1520046D046D046D() ^ 402053423), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            }
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1557040F040F040F040F("H\u000f\u0003\u0001rJ^bH@@[>\u0004\b*\u0016A\u0015\u0017*+c\"coiU\u001a\f_$a\u0011\u000fRR\u0016`W)\u0010\u0004P", (char) (C0418.m1516046D046D046D() ^ 1672317658), (char) (C0419.m1520046D046D046D() ^ 402053390), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            return bytes;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήςής$ήςήςςής, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/String;"}, k = 3, mv = {1, 1, 16})
    public static final class C0109<T> extends Lambda implements Function1<T, String> {

        /* JADX INFO: renamed from: ч04470447044704470447ч, reason: contains not printable characters */
        public static final C0109 f45904470447044704470447 = new C0109();

        public C0109() {
            super(1);
        }

        /* JADX INFO: renamed from: ЪЪ042AЪ042A042A042A, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final String invoke(T t) {
            return String.valueOf(t);
        }
    }

    /* JADX INFO: renamed from: Ъ042A042AЪ042A042A042A, reason: contains not printable characters */
    public static /* synthetic */ String m712042A042A042A042A042A(Map map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C0108.f4580447044704470447;
        }
        return m713042A042A042A042A042A(map, function1);
    }

    /* JADX INFO: renamed from: Ъ042AЪ042A042A042A042A, reason: contains not printable characters */
    public static final <K, V> String m713042A042A042A042A042A(Map<K, ? extends V> map, Function1<? super Map.Entry<? extends K, ? extends V>, byte[]> function1) {
        Intrinsics.checkParameterIsNotNull(map, C0441.m1557040F040F040F040F("\u007fr\u0001", (char) (C0418.m1516046D046D046D() ^ 1672317561), (char) (C0421.m1523046D046D046D046D() ^ (-2116079621)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1557040F040F040F040F("\u0012\u0014P'PVr<0", (char) (C0420.m1522046D046D() ^ 831682972), (char) (C0420.m1522046D046D() ^ 831682866), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        SHA256Digest sHA256Digest = new SHA256Digest();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) function1.invoke((Map.Entry) it.next());
            sHA256Digest.update(bArr, 0, bArr.length);
        }
        byte[] bArr2 = new byte[sHA256Digest.getDigestSize()];
        sHA256Digest.doFinal(bArr2, 0);
        String base64String = Base64.toBase64String(bArr2);
        Intrinsics.checkExpressionValueIsNotNull(base64String, C0441.m1559040F040F040F("~\u001d.\u001fnkd*$u\u0014%\u0016eb\u0001!\u001e\u0014\u0018\u0010O\u000f\u0007\u0018\fK", (char) (C0418.m1516046D046D046D() ^ 1672317686), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        return base64String;
    }

    /* JADX INFO: renamed from: ЪЪ042A042A042A042A042A, reason: contains not printable characters */
    public static /* synthetic */ String m714042A042A042A042A042A(CharSequence charSequence, Iterable iterable, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = C0109.f45904470447044704470447;
        }
        return m717047C(charSequence, iterable, function1);
    }

    /* JADX INFO: renamed from: ЪЪЪ042A042A042A042A, reason: contains not printable characters */
    public static final <K, V> String m715042A042A042A042A(Map<K, ? extends V> map) {
        return m712042A042A042A042A042A(map, null, 2, null);
    }

    /* JADX INFO: renamed from: Ѽ047CѼѼѼѼѼ, reason: contains not printable characters */
    public static final <T> String m716047C(CharSequence charSequence, Iterable<? extends T> iterable) {
        return m714042A042A042A042A042A(charSequence, iterable, null, 4, null);
    }

    /* JADX INFO: renamed from: ѼѼ047CѼѼѼѼ, reason: contains not printable characters */
    public static final <T> String m717047C(CharSequence charSequence, Iterable<? extends T> iterable, Function1<? super T, String> function1) {
        Intrinsics.checkParameterIsNotNull(charSequence, C0441.m1559040F040F040F("Nz2@W\u001a\u001f?w", (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        Intrinsics.checkParameterIsNotNull(iterable, C0441.m1559040F040F040F("9C3?--6.", (char) (C0419.m1520046D046D046D() ^ 402053460), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        return CollectionsKt.joinToString$default(iterable, charSequence, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, function1, 30, (Object) null);
    }
}

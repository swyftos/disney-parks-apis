package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0016\u0018\u0000 ]2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0000H\u0016¢\u0006\u0004\b \u0010\u0019J#\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!H\u0017¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020!H\u0010¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00020'2\u0006\u0010*\u001a\u00020!H\u0087\u0002¢\u0006\u0004\b+\u0010)J\u000f\u0010,\u001a\u00020!H\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0003H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0003H\u0010¢\u0006\u0004\b0\u0010/J'\u00105\u001a\u00020\t2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0010¢\u0006\u0004\b5\u00106J/\u0010:\u001a\u0002092\u0006\u00103\u001a\u00020!2\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0016¢\u0006\u0004\b:\u0010;J/\u0010<\u001a\u0002092\u0006\u00103\u001a\u00020!2\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0016¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u0002092\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u0002092\u0006\u0010A\u001a\u00020\u0000¢\u0006\u0004\bB\u0010@J!\u0010D\u001a\u00020!2\u0006\u00107\u001a\u00020\u00002\b\b\u0002\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bD\u0010EJ!\u0010F\u001a\u00020!2\u0006\u00107\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020!H\u0017¢\u0006\u0004\bF\u0010GJ!\u0010H\u001a\u00020!2\u0006\u00107\u001a\u00020\u00002\b\b\u0002\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bH\u0010EJ!\u0010I\u001a\u00020!2\u0006\u00107\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020!H\u0017¢\u0006\u0004\bI\u0010GJ\u001a\u0010K\u001a\u0002092\b\u00107\u001a\u0004\u0018\u00010JH\u0096\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020!H\u0016¢\u0006\u0004\bM\u0010-J\u0018\u0010N\u001a\u00020!2\u0006\u00107\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010Q\u001a\u0004\bR\u0010/R\"\u0010M\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bS\u0010$\u001a\u0004\bT\u0010-\"\u0004\bU\u0010VR$\u0010[\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010W\u001a\u0004\bX\u0010\u0012\"\u0004\bY\u0010ZR\u0011\u0010\\\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b\\\u0010-¨\u0006^"}, d2 = {"Lokio/g;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "Ljava/io/ObjectInputStream;", "in", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "Ljava/io/ObjectOutputStream;", "out", "writeObject", "(Ljava/io/ObjectOutputStream;)V", "", "N", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "H", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "a", "y", "()Lokio/g;", "E", "F", "algorithm", "e", "(Ljava/lang/String;)Lokio/g;", "o", "L", "", "beginIndex", "endIndex", "I", "(II)Lokio/g;", "pos", "", "t", "(I)B", "index", "h", "k", "()I", "M", "()[B", "s", "Lokio/e;", "buffer", "offset", "byteCount", "O", "(Lokio/e;II)V", "other", "otherOffset", "", "A", "(ILokio/g;II)Z", "B", "(I[BII)Z", "prefix", "G", "(Lokio/g;)Z", "suffix", "g", "fromIndex", "p", "(Lokio/g;I)I", "q", "([BI)I", "v", "w", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "c", "(Lokio/g;)I", "toString", "[B", "i", "b", "j", "C", "(I)V", "Ljava/lang/String;", "l", "D", "(Ljava/lang/String;)V", "utf8", "size", "d", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n42#2,7:365\n52#2:372\n55#2:373\n62#2,4:374\n66#2:379\n68#2:381\n74#2,23:382\n102#2,23:405\n129#2,2:428\n131#2,9:431\n143#2:440\n146#2:441\n149#2:442\n152#2:443\n160#2:444\n170#2,3:445\n169#2:448\n183#2,2:449\n188#2:451\n192#2:452\n196#2:453\n200#2:454\n204#2,7:455\n217#2:462\n221#2,8:463\n233#2,4:471\n242#2,5:475\n251#2,6:480\n257#2,9:487\n301#2,8:496\n129#2,2:504\n131#2,9:507\n312#2,9:516\n67#3:378\n73#3:380\n73#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"})
public class g implements Serializable, Comparable<g> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final g e = new g(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private transient int hashCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private transient String utf8;

    /* JADX INFO: renamed from: okio.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u0007*\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J\u0013\u0010\u0017\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0011J\u001b\u0010\u0019\u001a\u00020\u0007*\u00020\u00182\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lokio/g$a;", "", "<init>", "()V", "", "", "data", "Lokio/g;", "e", "([B)Lokio/g;", "", "offset", "byteCount", "f", "([BII)Lokio/g;", "", "d", "(Ljava/lang/String;)Lokio/g;", "Ljava/nio/charset/Charset;", "charset", "c", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/g;", "a", "b", "Ljava/io/InputStream;", "h", "(Ljava/io/InputStream;I)Lokio/g;", "", "serialVersionUID", "J", "EMPTY", "Lokio/g;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 ByteStringNonJs.kt\nokio/internal/-ByteStringNonJs\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n269#2:365\n273#2,3:366\n280#2,3:369\n287#2,2:372\n25#3:374\n27#3,7:376\n1#4:375\n1#4:383\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n*L\n234#1:365\n239#1:366,3\n251#1:369,3\n259#1:372,2\n262#1:374\n262#1:376,7\n262#1:375\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g g(Companion companion, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = b.c();
            }
            return companion.f(bArr, i, i2);
        }

        @JvmStatic
        @Nullable
        public final g a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bArrA = a.a(str);
            if (bArrA != null) {
                return new g(bArrA);
            }
            return null;
        }

        @JvmStatic
        @NotNull
        public final g b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((on0.c.b(str.charAt(i2)) << 4) + on0.c.b(str.charAt(i2 + 1)));
            }
            return new g(bArr);
        }

        @JvmStatic
        @JvmName(name = "encodeString")
        @NotNull
        public final g c(@NotNull String str, @NotNull Charset charset) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new g(bytes);
        }

        @JvmStatic
        @NotNull
        public final g d(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            g gVar = new g(u0.a(str));
            gVar.D(str);
            return gVar;
        }

        @JvmStatic
        @NotNull
        public final g e(@NotNull byte... data) {
            Intrinsics.checkNotNullParameter(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return new g(bArrCopyOf);
        }

        @JvmStatic
        @JvmName(name = "of")
        @NotNull
        public final g f(@NotNull byte[] bArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int iF = b.f(bArr, i2);
            b.b(bArr.length, i, iF);
            return new g(ArraysKt.copyOfRange(bArr, i, iF + i));
        }

        @JvmStatic
        @JvmName(name = "read")
        @NotNull
        public final g h(@NotNull InputStream inputStream, int i) throws IOException {
            Intrinsics.checkNotNullParameter(inputStream, "<this>");
            if (i < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i).toString());
            }
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new EOFException();
                }
                i2 += i3;
            }
            return new g(bArr);
        }

        private Companion() {
        }
    }

    public g(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        this.data = bArr;
    }

    public static /* synthetic */ g J(g gVar, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = b.c();
        }
        return gVar.I(i, i2);
    }

    @JvmStatic
    @NotNull
    public static final g d(@NotNull String str) {
        return INSTANCE.b(str);
    }

    @JvmStatic
    @NotNull
    public static final g f(@NotNull String str) {
        return INSTANCE.d(str);
    }

    public static /* synthetic */ int r(g gVar, g gVar2, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return gVar.p(gVar2, i);
    }

    private final void readObject(ObjectInputStream in) throws IllegalAccessException, NoSuchFieldException, IOException {
        g gVarH = INSTANCE.h(in, in.readInt());
        Field declaredField = g.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, gVarH.data);
    }

    private final void writeObject(ObjectOutputStream out) throws IOException {
        out.writeInt(this.data.length);
        out.write(this.data);
    }

    public static /* synthetic */ int x(g gVar, g gVar2, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i2 & 2) != 0) {
            i = b.c();
        }
        return gVar.v(gVar2, i);
    }

    @JvmStatic
    @JvmName(name = "of")
    @NotNull
    public static final g z(@NotNull byte[] bArr, int i, int i2) {
        return INSTANCE.f(bArr, i, i2);
    }

    public boolean A(int offset, @NotNull g other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.B(otherOffset, getData(), offset, byteCount);
    }

    public boolean B(int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && b.a(getData(), offset, other, otherOffset, byteCount);
    }

    public final void C(int i) {
        this.hashCode = i;
    }

    public final void D(@Nullable String str) {
        this.utf8 = str;
    }

    @NotNull
    public final g E() {
        return e("SHA-1");
    }

    @NotNull
    public final g F() {
        return e("SHA-256");
    }

    public final boolean G(@NotNull g prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return A(0, prefix, 0, prefix.size());
    }

    @NotNull
    public String H(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(this.data, charset);
    }

    @JvmOverloads
    @NotNull
    public g I(int beginIndex, int endIndex) {
        int iE = b.e(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iE <= getData().length) {
            if (iE - beginIndex >= 0) {
                return (beginIndex == 0 && iE == getData().length) ? this : new g(ArraysKt.copyOfRange(getData(), beginIndex, iE));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
    }

    @NotNull
    public g L() {
        for (int i = 0; i < getData().length; i++) {
            byte b = getData()[i];
            if (b >= 65 && b <= 90) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new g(bArrCopyOf);
            }
        }
        return this;
    }

    @NotNull
    public byte[] M() {
        byte[] data = getData();
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @NotNull
    public String N() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strC = u0.c(s());
        D(strC);
        return strC;
    }

    public void O(@NotNull e buffer, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        on0.b.c(this, buffer, offset, byteCount);
    }

    @NotNull
    public String a() {
        return a.c(getData(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull g other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int size = size();
        int size2 = other.size();
        int iMin = Math.min(size, size2);
        for (int i = 0; i < iMin; i++) {
            int iH = h(i) & 255;
            int iH2 = other.h(i) & 255;
            if (iH != iH2) {
                return iH < iH2 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    @NotNull
    public g e(@NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, size());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new g(bArrDigest);
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof g) {
            g gVar = (g) other;
            if (gVar.size() == getData().length && gVar.B(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(@NotNull g suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return A(size() - suffix.size(), suffix, 0, suffix.size());
    }

    @JvmName(name = "getByte")
    public final byte h(int index) {
        return t(index);
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        C(iHashCode);
        return iHashCode;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    public int k() {
        return getData().length;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    @NotNull
    public String o() {
        char[] cArr = new char[getData().length * 2];
        int i = 0;
        for (byte b : getData()) {
            int i2 = i + 1;
            cArr[i] = on0.b.d()[(b >> 4) & 15];
            i += 2;
            cArr[i2] = on0.b.d()[b & 15];
        }
        return StringsKt.concatToString(cArr);
    }

    @JvmOverloads
    public final int p(@NotNull g other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return q(other.s(), fromIndex);
    }

    @JvmOverloads
    public int q(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        int length = getData().length - other.length;
        int iMax = Math.max(fromIndex, 0);
        if (iMax > length) {
            return -1;
        }
        while (!b.a(getData(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @NotNull
    public byte[] s() {
        return getData();
    }

    @JvmName(name = "size")
    public final int size() {
        return k();
    }

    public byte t(int pos) {
        return getData()[pos];
    }

    @NotNull
    public String toString() {
        if (getData().length == 0) {
            return "[size=0]";
        }
        int iB = on0.b.b(getData(), 64);
        if (iB != -1) {
            String strN = N();
            String strSubstring = strN.substring(0, iB);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strSubstring, "\\", "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null);
            if (iB >= strN.length()) {
                return "[text=" + strReplace$default + ']';
            }
            return "[size=" + getData().length + " text=" + strReplace$default + "…]";
        }
        if (getData().length <= 64) {
            return "[hex=" + o() + ']';
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[size=");
        sb.append(getData().length);
        sb.append(" hex=");
        g gVar = this;
        int iE = b.e(gVar, 64);
        if (iE > gVar.getData().length) {
            throw new IllegalArgumentException(("endIndex > length(" + gVar.getData().length + ')').toString());
        }
        if (iE < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iE != gVar.getData().length) {
            gVar = new g(ArraysKt.copyOfRange(gVar.getData(), 0, iE));
        }
        sb.append(gVar.o());
        sb.append("…]");
        return sb.toString();
    }

    @JvmOverloads
    public final int v(@NotNull g other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return w(other.s(), fromIndex);
    }

    @JvmOverloads
    public int w(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int iMin = Math.min(b.e(this, fromIndex), getData().length - other.length); -1 < iMin; iMin--) {
            if (b.a(getData(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    @NotNull
    public final g y() {
        return e("MD5");
    }
}

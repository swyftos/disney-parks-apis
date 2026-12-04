package Eb;

import Ua.C0462d;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Eb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002£\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010)J\u000f\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010 J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020*2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020=H\u0016¢\u0006\u0004\bH\u0010?J\u0017\u0010J\u001a\u00020=2\u0006\u0010I\u001a\u00020\u000fH\u0016¢\u0006\u0004\bJ\u0010AJ\u000f\u0010K\u001a\u00020*H\u0016¢\u0006\u0004\bK\u0010,J\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020L2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010:\u001a\u00020LH\u0016¢\u0006\u0004\bQ\u0010RJ'\u0010S\u001a\u00020*2\u0006\u0010:\u001a\u00020L2\u0006\u0010\u001c\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020*2\u0006\u0010:\u001a\u00020UH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0011¢\u0006\u0004\bX\u0010\u0006J\u0017\u0010Y\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bY\u0010\u0013J\u0017\u0010[\u001a\u00020\u00002\u0006\u0010Z\u001a\u000200H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=H\u0016¢\u0006\u0004\b^\u0010_J'\u0010b\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=2\u0006\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020*H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00002\u0006\u0010d\u001a\u00020*H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bg\u0010hJ/\u0010i\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=2\u0006\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020*2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00002\u0006\u0010k\u001a\u00020LH\u0016¢\u0006\u0004\bl\u0010mJ'\u0010n\u001a\u00020\u00002\u0006\u0010k\u001a\u00020L2\u0006\u0010\u001c\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*H\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020*2\u0006\u0010k\u001a\u00020UH\u0016¢\u0006\u0004\bp\u0010WJ\u0017\u0010r\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00020\u00002\u0006\u0010k\u001a\u00020q2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u00002\u0006\u0010v\u001a\u00020*H\u0016¢\u0006\u0004\bw\u0010fJ\u0017\u0010y\u001a\u00020\u00002\u0006\u0010x\u001a\u00020*H\u0016¢\u0006\u0004\by\u0010fJ\u0017\u0010{\u001a\u00020\u00002\u0006\u0010z\u001a\u00020*H\u0016¢\u0006\u0004\b{\u0010fJ\u0017\u0010}\u001a\u00020\u00002\u0006\u0010|\u001a\u00020\u000fH\u0016¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\u00002\u0006\u0010|\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u007f\u0010~J\u001c\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0080\u0001\u001a\u00020*H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\"\u0010\u0084\u0001\u001a\u00020\u00112\u0006\u0010k\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J \u0010V\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0005\bV\u0010\u0086\u0001J,\u0010\u0089\u0001\u001a\u00020\u000f2\u0006\u0010v\u001a\u00020!2\u0007\u0010\u0087\u0001\u001a\u00020\u000f2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001b\u0010\u008c\u0001\u001a\u00020\u000f2\u0007\u0010\u008b\u0001\u001a\u000200H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J$\u0010\u008e\u0001\u001a\u00020\u000f2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010x\u001a\u00020\u000f2\u0007\u0010\u0090\u0001\u001a\u000200H\u0016¢\u0006\u0005\bx\u0010\u008d\u0001J$\u0010\u0091\u0001\u001a\u00020\u000f2\u0007\u0010\u0090\u0001\u001a\u0002002\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u008f\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0006J\u0011\u0010\u0093\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u000eJ\u0011\u0010\u0094\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0094\u0001\u0010\u0006J\u0013\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001f\u0010\u009a\u0001\u001a\u00020\f2\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0096\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020*H\u0016¢\u0006\u0005\b\u009c\u0001\u0010,J\u0011\u0010\u009d\u0001\u001a\u00020=H\u0016¢\u0006\u0005\b\u009d\u0001\u0010?J\u000f\u0010\u009e\u0001\u001a\u00020\u0000¢\u0006\u0005\b\u009e\u0001\u0010\bJ\u0011\u0010\u009f\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\bJ\u000f\u0010 \u0001\u001a\u000200¢\u0006\u0005\b \u0001\u00102J\u0018\u0010¡\u0001\u001a\u0002002\u0006\u0010\u0010\u001a\u00020*¢\u0006\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R/\u0010ª\u0001\u001a\u00020\u000f2\u0007\u0010¦\u0001\u001a\u00020\u000f8G@@X\u0086\u000e¢\u0006\u0015\n\u0005\bv\u0010§\u0001\u001a\u0005\b¨\u0001\u0010 \"\u0005\b©\u0001\u0010\u0013R\u0015\u0010«\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\b¨\u0006¬\u0001"}, d2 = {"LEb/d;", "LEb/f;", "LEb/e;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "p", "()LEb/d;", "Ljava/io/OutputStream;", "K0", "()Ljava/io/OutputStream;", "", "r0", "()Z", "", "byteCount", "Lza/G;", "d0", "(J)V", "f", "(J)Z", "peek", "()LEb/f;", "Ljava/io/InputStream;", "T0", "()Ljava/io/InputStream;", "out", "offset", "j0", "(LEb/d;JJ)LEb/d;", "Z", "()J", "", "readByte", "()B", "pos", "q0", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "V0", "U0", "S0", "LEb/g;", "H0", "()LEb/g;", "i0", "(J)LEb/g;", "LEb/q;", "options", "A", "(LEb/q;)I", "LEb/y;", "sink", "u", "(LEb/y;)J", "", "X0", "()Ljava/lang/String;", "Y0", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "B0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "W0", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "S", "limit", "B", "Z0", "", "p0", "()[B", "V", "(J)[B", "N0", "([B)V", "L0", "([BII)I", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "U", "l", "byteString", "f1", "(LEb/g;)LEb/d;", "string", "q1", "(Ljava/lang/String;)LEb/d;", "beginIndex", "endIndex", "r1", "(Ljava/lang/String;II)LEb/d;", "codePoint", "s1", "(I)LEb/d;", "p1", "(Ljava/lang/String;Ljava/nio/charset/Charset;)LEb/d;", "o1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)LEb/d;", "source", "h1", "([B)LEb/d;", "i1", "([BII)LEb/d;", "write", "LEb/A;", "h0", "(LEb/A;)J", "g1", "(LEb/A;J)LEb/d;", "b", "j1", "s", "n1", "i", "m1", "v", "k1", "(J)LEb/d;", "l1", "minimumCapacity", "LEb/v;", "e1", "(I)LEb/v;", "R0", "(LEb/d;J)V", "(LEb/d;J)J", "fromIndex", "toIndex", "w0", "(BJJ)J", "bytes", "z", "(LEb/g;)J", "E0", "(LEb/g;J)J", "targetBytes", "F0", "flush", "isOpen", "close", "LEb/B;", "timeout", "()LEb/B;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "b0", "Y", "c1", "d1", "(I)LEb/g;", "a", "LEb/v;", "head", "<set-?>", "J", "b1", "a1", "size", "buffer", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0325d implements f, e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public v head;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: Eb.d$a */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"LEb/d$a;", "Ljava/io/Closeable;", "<init>", "()V", "Lza/G;", "close", "LEb/d;", "a", "LEb/d;", "buffer", "LEb/v;", "b", "LEb/v;", "getSegment$okio", "()LEb/v;", "(LEb/v;)V", "segment", "", "c", "J", "offset", "", "d", "[B", "data", "", "e", "I", "start", "f", "end", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public C0325d buffer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private v segment;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public byte[] data;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long offset = -1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int start = -1;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int end = -1;

        public final void a(v vVar) {
            this.segment = vVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            a(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }
    }

    /* JADX INFO: renamed from: Eb.d$c */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Eb/d$c", "Ljava/io/OutputStream;", "", "b", "Lza/G;", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C0325d.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b) {
            C0325d.this.s0(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            C1346t.f(data, "data");
            C0325d.this.D0(data, offset, byteCount);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    @Override // Eb.f
    public int A(q options) throws EOFException {
        C1346t.f(options, "options");
        int iE = Fb.a.e(this, options, false, 2, null);
        if (iE == -1) {
            return -1;
        }
        l(options.getByteStrings()[iE].x());
        return iE;
    }

    @Override // Eb.f
    public String B(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jW0 = w0((byte) 10, 0L, j);
        if (jW0 != -1) {
            return Fb.a.c(this, jW0);
        }
        if (j < getSize() && q0(j - 1) == 13 && q0(j) == 10) {
            return Fb.a.c(this, j);
        }
        C0325d c0325d = new C0325d();
        j0(c0325d, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + c0325d.H0().o() + (char) 8230);
    }

    @Override // Eb.f
    public String B0(Charset charset) {
        C1346t.f(charset, "charset");
        return W0(this.size, charset);
    }

    public long E0(g bytes, long fromIndex) throws IOException {
        int i;
        long j = fromIndex;
        C1346t.f(bytes, "bytes");
        if (bytes.x() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        v vVar = this.head;
        if (vVar == null) {
            return -1L;
        }
        if (getSize() - j < j) {
            size = getSize();
            while (size > j) {
                vVar = vVar.prev;
                C1346t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            byte[] bArrP = bytes.p();
            byte b2 = bArrP[0];
            int iX = bytes.x();
            long size2 = (getSize() - ((long) iX)) + 1;
            while (size < size2) {
                byte[] bArr = vVar.data;
                int iMin = (int) Math.min(vVar.limit, (((long) vVar.pos) + size2) - size);
                i = (int) ((((long) vVar.pos) + j) - size);
                while (i < iMin) {
                    if (bArr[i] != b2 || !Fb.a.b(vVar, i + 1, bArrP, 1, iX)) {
                        i++;
                    }
                }
                size += (long) (vVar.limit - vVar.pos);
                vVar = vVar.next;
                C1346t.c(vVar);
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j2 = ((long) (vVar.limit - vVar.pos)) + size;
            if (j2 > j) {
                break;
            }
            vVar = vVar.next;
            C1346t.c(vVar);
            size = j2;
        }
        byte[] bArrP2 = bytes.p();
        byte b3 = bArrP2[0];
        int iX2 = bytes.x();
        long size3 = (getSize() - ((long) iX2)) + 1;
        while (size < size3) {
            byte[] bArr2 = vVar.data;
            long j3 = size3;
            int iMin2 = (int) Math.min(vVar.limit, (((long) vVar.pos) + size3) - size);
            i = (int) ((((long) vVar.pos) + j) - size);
            while (i < iMin2) {
                if (bArr2[i] == b3 && Fb.a.b(vVar, i + 1, bArrP2, 1, iX2)) {
                }
                i++;
            }
            size += (long) (vVar.limit - vVar.pos);
            vVar = vVar.next;
            C1346t.c(vVar);
            size3 = j3;
            j = size;
        }
        return -1L;
        return ((long) (i - vVar.pos)) + size;
    }

    public long F0(g targetBytes, long fromIndex) {
        int i;
        int i2;
        C1346t.f(targetBytes, "targetBytes");
        long size = 0;
        if (fromIndex < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex).toString());
        }
        v vVar = this.head;
        if (vVar == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                vVar = vVar.prev;
                C1346t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            if (targetBytes.x() == 2) {
                byte bJ = targetBytes.j(0);
                byte bJ2 = targetBytes.j(1);
                while (size < getSize()) {
                    byte[] bArr = vVar.data;
                    i = (int) ((((long) vVar.pos) + fromIndex) - size);
                    int i3 = vVar.limit;
                    while (true) {
                        if (i >= i3) {
                            size += (long) (vVar.limit - vVar.pos);
                            vVar = vVar.next;
                            C1346t.c(vVar);
                            fromIndex = size;
                        } else {
                            byte b2 = bArr[i];
                            if (b2 == bJ || b2 == bJ2) {
                                i2 = vVar.pos;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrP = targetBytes.p();
                while (size < getSize()) {
                    byte[] bArr2 = vVar.data;
                    i = (int) ((((long) vVar.pos) + fromIndex) - size);
                    int i4 = vVar.limit;
                    while (true) {
                        if (i < i4) {
                            byte b3 = bArr2[i];
                            int length = bArrP.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    i++;
                                } else if (b3 == bArrP[i5]) {
                                    i2 = vVar.pos;
                                } else {
                                    i5++;
                                }
                            }
                        } else {
                            size += (long) (vVar.limit - vVar.pos);
                            vVar = vVar.next;
                            C1346t.c(vVar);
                            fromIndex = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j = ((long) (vVar.limit - vVar.pos)) + size;
            if (j > fromIndex) {
                break;
            }
            vVar = vVar.next;
            C1346t.c(vVar);
            size = j;
        }
        if (targetBytes.x() == 2) {
            byte bJ3 = targetBytes.j(0);
            byte bJ4 = targetBytes.j(1);
            while (size < getSize()) {
                byte[] bArr3 = vVar.data;
                i = (int) ((((long) vVar.pos) + fromIndex) - size);
                int i6 = vVar.limit;
                while (true) {
                    if (i >= i6) {
                        size += (long) (vVar.limit - vVar.pos);
                        vVar = vVar.next;
                        C1346t.c(vVar);
                        fromIndex = size;
                    } else {
                        byte b4 = bArr3[i];
                        if (b4 == bJ3 || b4 == bJ4) {
                            i2 = vVar.pos;
                        } else {
                            i++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrP2 = targetBytes.p();
            while (size < getSize()) {
                byte[] bArr4 = vVar.data;
                i = (int) ((((long) vVar.pos) + fromIndex) - size);
                int i7 = vVar.limit;
                while (true) {
                    if (i < i7) {
                        byte b5 = bArr4[i];
                        int length2 = bArrP2.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length2) {
                                i++;
                            } else if (b5 == bArrP2[i8]) {
                                i2 = vVar.pos;
                            } else {
                                i8++;
                            }
                        }
                    } else {
                        size += (long) (vVar.limit - vVar.pos);
                        vVar = vVar.next;
                        C1346t.c(vVar);
                        fromIndex = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + size;
    }

    @Override // Eb.f
    public g H0() {
        return i0(getSize());
    }

    public OutputStream K0() {
        return new c();
    }

    public int L0(byte[] sink, int offset, int byteCount) {
        C1346t.f(sink, "sink");
        C0323b.b(sink.length, offset, byteCount);
        v vVar = this.head;
        if (vVar == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, vVar.limit - vVar.pos);
        byte[] bArr = vVar.data;
        int i = vVar.pos;
        C1314j.e(bArr, sink, offset, i, i + iMin);
        vVar.pos += iMin;
        a1(getSize() - ((long) iMin));
        if (vVar.pos == vVar.limit) {
            this.head = vVar.b();
            w.b(vVar);
        }
        return iMin;
    }

    public void N0(byte[] sink) throws EOFException {
        C1346t.f(sink, "sink");
        int i = 0;
        while (i < sink.length) {
            int iL0 = L0(sink, i, sink.length - i);
            if (iL0 == -1) {
                throw new EOFException();
            }
            i += iL0;
        }
    }

    @Override // Eb.y
    public void R0(C0325d source, long byteCount) {
        v vVar;
        C1346t.f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        C0323b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            v vVar2 = source.head;
            C1346t.c(vVar2);
            int i = vVar2.limit;
            v vVar3 = source.head;
            C1346t.c(vVar3);
            if (byteCount < i - vVar3.pos) {
                v vVar4 = this.head;
                if (vVar4 != null) {
                    C1346t.c(vVar4);
                    vVar = vVar4.prev;
                } else {
                    vVar = null;
                }
                if (vVar != null && vVar.owner) {
                    if ((((long) vVar.limit) + byteCount) - ((long) (vVar.shared ? 0 : vVar.pos)) <= 8192) {
                        v vVar5 = source.head;
                        C1346t.c(vVar5);
                        vVar5.f(vVar, (int) byteCount);
                        source.a1(source.getSize() - byteCount);
                        a1(getSize() + byteCount);
                        return;
                    }
                }
                v vVar6 = source.head;
                C1346t.c(vVar6);
                source.head = vVar6.e((int) byteCount);
            }
            v vVar7 = source.head;
            C1346t.c(vVar7);
            long j = vVar7.limit - vVar7.pos;
            source.head = vVar7.b();
            v vVar8 = this.head;
            if (vVar8 == null) {
                this.head = vVar7;
                vVar7.prev = vVar7;
                vVar7.next = vVar7;
            } else {
                C1346t.c(vVar8);
                v vVar9 = vVar8.prev;
                C1346t.c(vVar9);
                vVar9.c(vVar7).a();
            }
            source.a1(source.getSize() - j);
            a1(getSize() + j);
            byteCount -= j;
        }
    }

    @Override // Eb.f
    public String S() throws EOFException {
        return B(Long.MAX_VALUE);
    }

    @Override // Eb.f
    public long S0() throws EOFException {
        int i;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            v vVar = this.head;
            C1346t.c(vVar);
            byte[] bArr = vVar.data;
            int i3 = vVar.pos;
            int i4 = vVar.limit;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                if (b2 >= 48 && b2 <= 57) {
                    i = b2 - 48;
                } else if (b2 >= 97 && b2 <= 102) {
                    i = b2 - 87;
                } else {
                    if (b2 < 65 || b2 > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C0323b.h(b2));
                    }
                    i = b2 - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new C0325d().G0(j).s0(b2).X0());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.head = vVar.b();
                w.b(vVar);
            } else {
                vVar.pos = i3;
            }
            if (z) {
                break;
            }
        } while (this.head != null);
        a1(getSize() - ((long) i2));
        return j;
    }

    @Override // Eb.f
    public InputStream T0() {
        return new b();
    }

    public final void U() throws EOFException {
        l(getSize());
    }

    public int U0() throws EOFException {
        return C0323b.f(readInt());
    }

    @Override // Eb.f
    public byte[] V(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        N0(bArr);
        return bArr;
    }

    public short V0() throws EOFException {
        return C0323b.g(readShort());
    }

    public String W0(long byteCount, Charset charset) throws EOFException {
        C1346t.f(charset, "charset");
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return "";
        }
        v vVar = this.head;
        C1346t.c(vVar);
        int i = vVar.pos;
        if (((long) i) + byteCount > vVar.limit) {
            return new String(V(byteCount), charset);
        }
        int i2 = (int) byteCount;
        String str = new String(vVar.data, i, i2, charset);
        int i3 = vVar.pos + i2;
        vVar.pos = i3;
        this.size -= byteCount;
        if (i3 == vVar.limit) {
            this.head = vVar.b();
            w.b(vVar);
        }
        return str;
    }

    public String X0() {
        return W0(this.size, C0462d.UTF_8);
    }

    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C0325d clone() {
        return b0();
    }

    public String Y0(long byteCount) throws EOFException {
        return W0(byteCount, C0462d.UTF_8);
    }

    public final long Z() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        v vVar = this.head;
        C1346t.c(vVar);
        v vVar2 = vVar.prev;
        C1346t.c(vVar2);
        int i = vVar2.limit;
        return (i >= 8192 || !vVar2.owner) ? size : size - ((long) (i - vVar2.pos));
    }

    public int Z0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (getSize() == 0) {
            throw new EOFException();
        }
        byte bQ0 = q0(0L);
        if ((bQ0 & 128) == 0) {
            i = bQ0 & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bQ0 & 224) == 192) {
            i = bQ0 & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bQ0 & 240) == 224) {
            i = bQ0 & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bQ0 & 248) != 240) {
                l(1L);
                return 65533;
            }
            i = bQ0 & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (getSize() < j) {
            throw new EOFException("size < " + i2 + ": " + getSize() + " (to read code point prefixed 0x" + C0323b.h(bQ0) + ')');
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bQ1 = q0(j2);
            if ((bQ1 & 192) != 128) {
                l(j2);
                return 65533;
            }
            i = (i << 6) | (bQ1 & 63);
        }
        l(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public final void a1(long j) {
        this.size = j;
    }

    public final C0325d b0() {
        C0325d c0325d = new C0325d();
        if (getSize() == 0) {
            return c0325d;
        }
        v vVar = this.head;
        C1346t.c(vVar);
        v vVarD = vVar.d();
        c0325d.head = vVarD;
        vVarD.prev = vVarD;
        vVarD.next = vVarD;
        for (v vVar2 = vVar.next; vVar2 != vVar; vVar2 = vVar2.next) {
            v vVar3 = vVarD.prev;
            C1346t.c(vVar3);
            C1346t.c(vVar2);
            vVar3.c(vVar2.d());
        }
        c0325d.a1(getSize());
        return c0325d;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final g c1() {
        if (getSize() <= 2147483647L) {
            return d1((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    @Override // Eb.f
    public void d0(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    public final g d1(int byteCount) {
        if (byteCount == 0) {
            return g.e;
        }
        C0323b.b(getSize(), 0L, byteCount);
        v vVar = this.head;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < byteCount) {
            C1346t.c(vVar);
            int i4 = vVar.limit;
            int i5 = vVar.pos;
            if (i4 == i5) {
                throw new AssertionError("s.limit == s.pos");
            }
            i2 += i4 - i5;
            i3++;
            vVar = vVar.next;
        }
        byte[][] bArr = new byte[i3][];
        int[] iArr = new int[i3 * 2];
        v vVar2 = this.head;
        int i6 = 0;
        while (i < byteCount) {
            C1346t.c(vVar2);
            bArr[i6] = vVar2.data;
            i += vVar2.limit - vVar2.pos;
            iArr[i6] = Math.min(i, byteCount);
            iArr[i6 + i3] = vVar2.pos;
            vVar2.shared = true;
            i6++;
            vVar2 = vVar2.next;
        }
        return new x(bArr, iArr);
    }

    public final v e1(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        v vVar = this.head;
        if (vVar != null) {
            C1346t.c(vVar);
            v vVar2 = vVar.prev;
            C1346t.c(vVar2);
            return (vVar2.limit + minimumCapacity > 8192 || !vVar2.owner) ? vVar2.c(w.c()) : vVar2;
        }
        v vVarC = w.c();
        this.head = vVarC;
        vVarC.prev = vVarC;
        vVarC.next = vVarC;
        return vVarC;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0325d)) {
            return false;
        }
        C0325d c0325d = (C0325d) other;
        if (getSize() != c0325d.getSize()) {
            return false;
        }
        if (getSize() == 0) {
            return true;
        }
        v vVar = this.head;
        C1346t.c(vVar);
        v vVar2 = c0325d.head;
        C1346t.c(vVar2);
        int i = vVar.pos;
        int i2 = vVar2.pos;
        long j = 0;
        while (j < getSize()) {
            long jMin = Math.min(vVar.limit - i, vVar2.limit - i2);
            long j2 = 0;
            while (j2 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (vVar.data[i] != vVar2.data[i2]) {
                    return false;
                }
                j2++;
                i = i3;
                i2 = i4;
            }
            if (i == vVar.limit) {
                vVar = vVar.next;
                C1346t.c(vVar);
                i = vVar.pos;
            }
            if (i2 == vVar2.limit) {
                vVar2 = vVar2.next;
                C1346t.c(vVar2);
                i2 = vVar2.pos;
            }
            j += jMin;
        }
        return true;
    }

    @Override // Eb.f
    public boolean f(long byteCount) {
        return this.size >= byteCount;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public C0325d x(g byteString) {
        C1346t.f(byteString, "byteString");
        byteString.D(this, 0, byteString.x());
        return this;
    }

    public C0325d g1(A source, long byteCount) throws IOException {
        C1346t.f(source, "source");
        while (byteCount > 0) {
            long j = source.read(this, byteCount);
            if (j == -1) {
                throw new EOFException();
            }
            byteCount -= j;
        }
        return this;
    }

    @Override // Eb.e
    public long h0(A source) throws IOException {
        C1346t.f(source, "source");
        long j = 0;
        while (true) {
            long j2 = source.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C0325d X(byte[] source) {
        C1346t.f(source, "source");
        return D0(source, 0, source.length);
    }

    public int hashCode() {
        v vVar = this.head;
        if (vVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = vVar.limit;
            for (int i3 = vVar.pos; i3 < i2; i3++) {
                i = (i * 31) + vVar.data[i3];
            }
            vVar = vVar.next;
            C1346t.c(vVar);
        } while (vVar != this.head);
        return i;
    }

    @Override // Eb.f
    public g i0(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < 4096) {
            return new g(V(byteCount));
        }
        g gVarD1 = d1((int) byteCount);
        l(byteCount);
        return gVarD1;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public C0325d D0(byte[] source, int offset, int byteCount) {
        C1346t.f(source, "source");
        long j = byteCount;
        C0323b.b(source.length, offset, j);
        int i = byteCount + offset;
        while (offset < i) {
            v vVarE1 = e1(1);
            int iMin = Math.min(i - offset, 8192 - vVarE1.limit);
            int i2 = offset + iMin;
            C1314j.e(source, vVarE1.data, vVarE1.limit, offset, i2);
            vVarE1.limit += iMin;
            offset = i2;
        }
        a1(getSize() + j);
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final C0325d j0(C0325d out, long offset, long byteCount) {
        C1346t.f(out, "out");
        long j = offset;
        C0323b.b(getSize(), j, byteCount);
        if (byteCount != 0) {
            out.a1(out.getSize() + byteCount);
            v vVar = this.head;
            while (true) {
                C1346t.c(vVar);
                int i = vVar.limit;
                int i2 = vVar.pos;
                if (j < i - i2) {
                    break;
                }
                j -= (long) (i - i2);
                vVar = vVar.next;
            }
            v vVar2 = vVar;
            long j2 = byteCount;
            while (j2 > 0) {
                C1346t.c(vVar2);
                v vVarD = vVar2.d();
                int i3 = vVarD.pos + ((int) j);
                vVarD.pos = i3;
                vVarD.limit = Math.min(i3 + ((int) j2), vVarD.limit);
                v vVar3 = out.head;
                if (vVar3 == null) {
                    vVarD.prev = vVarD;
                    vVarD.next = vVarD;
                    out.head = vVarD;
                } else {
                    C1346t.c(vVar3);
                    v vVar4 = vVar3.prev;
                    C1346t.c(vVar4);
                    vVar4.c(vVarD);
                }
                j2 -= (long) (vVarD.limit - vVarD.pos);
                vVar2 = vVar2.next;
                j = 0;
            }
        }
        return this;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public C0325d s0(int b2) {
        v vVarE1 = e1(1);
        byte[] bArr = vVarE1.data;
        int i = vVarE1.limit;
        vVarE1.limit = i + 1;
        bArr[i] = (byte) b2;
        a1(getSize() + 1);
        return this;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public C0325d e0(long v) {
        boolean z;
        if (v == 0) {
            return s0(48);
        }
        int i = 1;
        if (v < 0) {
            v = -v;
            if (v < 0) {
                return I("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (v < 100000000) {
            if (v < 10000) {
                if (v >= 100) {
                    i = v < 1000 ? 3 : 4;
                } else if (v >= 10) {
                    i = 2;
                }
            } else if (v < 1000000) {
                i = v < 100000 ? 5 : 6;
            } else {
                i = v < 10000000 ? 7 : 8;
            }
        } else if (v < 1000000000000L) {
            if (v < 10000000000L) {
                i = v < 1000000000 ? 9 : 10;
            } else {
                i = v < 100000000000L ? 11 : 12;
            }
        } else if (v < 1000000000000000L) {
            if (v < 10000000000000L) {
                i = 13;
            } else {
                i = v < 100000000000000L ? 14 : 15;
            }
        } else if (v < 100000000000000000L) {
            i = v < 10000000000000000L ? 16 : 17;
        } else {
            i = v < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        v vVarE1 = e1(i);
        byte[] bArr = vVarE1.data;
        int i2 = vVarE1.limit + i;
        while (v != 0) {
            long j = 10;
            i2--;
            bArr[i2] = Fb.a.a()[(int) (v % j)];
            v /= j;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        vVarE1.limit += i;
        a1(getSize() + ((long) i));
        return this;
    }

    @Override // Eb.f
    public void l(long byteCount) throws EOFException {
        while (byteCount > 0) {
            v vVar = this.head;
            if (vVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, vVar.limit - vVar.pos);
            long j = iMin;
            a1(getSize() - j);
            byteCount -= j;
            int i = vVar.pos + iMin;
            vVar.pos = i;
            if (i == vVar.limit) {
                this.head = vVar.b();
                w.b(vVar);
            }
        }
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public C0325d G0(long v) {
        if (v == 0) {
            return s0(48);
        }
        long j = (v >>> 1) | v;
        long j2 = j | (j >>> 2);
        long j3 = j2 | (j2 >>> 4);
        long j4 = j3 | (j3 >>> 8);
        long j5 = j4 | (j4 >>> 16);
        long j6 = j5 | (j5 >>> 32);
        long j7 = j6 - ((j6 >>> 1) & 6148914691236517205L);
        long j8 = ((j7 >>> 2) & 3689348814741910323L) + (j7 & 3689348814741910323L);
        long j10 = ((j8 >>> 4) + j8) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        v vVarE1 = e1(i);
        byte[] bArr = vVarE1.data;
        int i2 = vVarE1.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = Fb.a.a()[(int) (15 & v)];
            v >>>= 4;
        }
        vVarE1.limit += i;
        a1(getSize() + ((long) i));
        return this;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public C0325d v(int i) {
        v vVarE1 = e1(4);
        byte[] bArr = vVarE1.data;
        int i2 = vVarE1.limit;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        vVarE1.limit = i2 + 4;
        a1(getSize() + 4);
        return this;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public C0325d m0(int s) {
        v vVarE1 = e1(2);
        byte[] bArr = vVarE1.data;
        int i = vVarE1.limit;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & 255);
        vVarE1.limit = i + 2;
        a1(getSize() + 2);
        return this;
    }

    public C0325d o1(String string, int beginIndex, int endIndex, Charset charset) {
        C1346t.f(string, "string");
        C1346t.f(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (C1346t.a(charset, C0462d.UTF_8)) {
            return M(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        C1346t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        C1346t.e(bytes, "this as java.lang.String).getBytes(charset)");
        return D0(bytes, 0, bytes.length);
    }

    @Override // Eb.f
    public byte[] p0() {
        return V(getSize());
    }

    public C0325d p1(String string, Charset charset) {
        C1346t.f(string, "string");
        C1346t.f(charset, "charset");
        return o1(string, 0, string.length(), charset);
    }

    @Override // Eb.f
    public f peek() {
        return n.b(new s(this));
    }

    public final byte q0(long pos) {
        C0323b.b(getSize(), pos, 1L);
        v vVar = this.head;
        if (vVar == null) {
            C1346t.c(null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                vVar = vVar.prev;
                C1346t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            C1346t.c(vVar);
            return vVar.data[(int) ((((long) vVar.pos) + pos) - size)];
        }
        long j = 0;
        while (true) {
            long j2 = ((long) (vVar.limit - vVar.pos)) + j;
            if (j2 > pos) {
                C1346t.c(vVar);
                return vVar.data[(int) ((((long) vVar.pos) + pos) - j)];
            }
            vVar = vVar.next;
            C1346t.c(vVar);
            j = j2;
        }
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C0325d I(String string) {
        C1346t.f(string, "string");
        return M(string, 0, string.length());
    }

    @Override // Eb.f
    public boolean r0() {
        return this.size == 0;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C0325d M(String string, int beginIndex, int endIndex) {
        char cCharAt;
        C1346t.f(string, "string");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        while (beginIndex < endIndex) {
            char cCharAt2 = string.charAt(beginIndex);
            if (cCharAt2 < 128) {
                v vVarE1 = e1(1);
                byte[] bArr = vVarE1.data;
                int i = vVarE1.limit - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i);
                int i2 = beginIndex + 1;
                bArr[beginIndex + i] = (byte) cCharAt2;
                while (true) {
                    beginIndex = i2;
                    if (beginIndex >= iMin || (cCharAt = string.charAt(beginIndex)) >= 128) {
                        break;
                    }
                    i2 = beginIndex + 1;
                    bArr[beginIndex + i] = (byte) cCharAt;
                }
                int i3 = vVarE1.limit;
                int i4 = (i + beginIndex) - i3;
                vVarE1.limit = i3 + i4;
                a1(getSize() + ((long) i4));
            } else {
                if (cCharAt2 < 2048) {
                    v vVarE2 = e1(2);
                    byte[] bArr2 = vVarE2.data;
                    int i5 = vVarE2.limit;
                    bArr2[i5] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i5 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    vVarE2.limit = i5 + 2;
                    a1(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    v vVarE3 = e1(3);
                    byte[] bArr3 = vVarE3.data;
                    int i6 = vVarE3.limit;
                    bArr3[i6] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i6 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i6 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    vVarE3.limit = i6 + 3;
                    a1(getSize() + 3);
                } else {
                    int i7 = beginIndex + 1;
                    char cCharAt3 = i7 < endIndex ? string.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        s0(63);
                        beginIndex = i7;
                    } else {
                        int i8 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        v vVarE4 = e1(4);
                        byte[] bArr4 = vVarE4.data;
                        int i10 = vVarE4.limit;
                        bArr4[i10] = (byte) ((i8 >> 18) | 240);
                        bArr4[i10 + 1] = (byte) (((i8 >> 12) & 63) | 128);
                        bArr4[i10 + 2] = (byte) (((i8 >> 6) & 63) | 128);
                        bArr4[i10 + 3] = (byte) ((i8 & 63) | 128);
                        vVarE4.limit = i10 + 4;
                        a1(getSize() + 4);
                        beginIndex += 2;
                    }
                }
                beginIndex++;
            }
        }
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) throws IOException {
        C1346t.f(sink, "sink");
        v vVar = this.head;
        if (vVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), vVar.limit - vVar.pos);
        sink.put(vVar.data, vVar.pos, iMin);
        int i = vVar.pos + iMin;
        vVar.pos = i;
        this.size -= (long) iMin;
        if (i == vVar.limit) {
            this.head = vVar.b();
            w.b(vVar);
        }
        return iMin;
    }

    @Override // Eb.f
    public byte readByte() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        v vVar = this.head;
        C1346t.c(vVar);
        int i = vVar.pos;
        int i2 = vVar.limit;
        int i3 = i + 1;
        byte b2 = vVar.data[i];
        a1(getSize() - 1);
        if (i3 != i2) {
            vVar.pos = i3;
            return b2;
        }
        this.head = vVar.b();
        w.b(vVar);
        return b2;
    }

    @Override // Eb.f
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        v vVar = this.head;
        C1346t.c(vVar);
        int i = vVar.pos;
        int i2 = vVar.limit;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = vVar.data;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        a1(getSize() - 4);
        if (i5 != i2) {
            vVar.pos = i5;
            return i6;
        }
        this.head = vVar.b();
        w.b(vVar);
        return i6;
    }

    @Override // Eb.f
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        v vVar = this.head;
        C1346t.c(vVar);
        int i = vVar.pos;
        int i2 = vVar.limit;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = vVar.data;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        a1(getSize() - 2);
        if (i5 == i2) {
            this.head = vVar.b();
            w.b(vVar);
        } else {
            vVar.pos = i5;
        }
        return (short) i6;
    }

    @Override // Eb.f
    public long s(g targetBytes) {
        C1346t.f(targetBytes, "targetBytes");
        return F0(targetBytes, 0L);
    }

    public C0325d s1(int codePoint) {
        if (codePoint < 128) {
            s0(codePoint);
            return this;
        }
        if (codePoint < 2048) {
            v vVarE1 = e1(2);
            byte[] bArr = vVarE1.data;
            int i = vVarE1.limit;
            bArr[i] = (byte) ((codePoint >> 6) | 192);
            bArr[i + 1] = (byte) ((codePoint & 63) | 128);
            vVarE1.limit = i + 2;
            a1(getSize() + 2);
            return this;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            s0(63);
            return this;
        }
        if (codePoint < 65536) {
            v vVarE2 = e1(3);
            byte[] bArr2 = vVarE2.data;
            int i2 = vVarE2.limit;
            bArr2[i2] = (byte) ((codePoint >> 12) | 224);
            bArr2[i2 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr2[i2 + 2] = (byte) ((codePoint & 63) | 128);
            vVarE2.limit = i2 + 3;
            a1(getSize() + 3);
            return this;
        }
        if (codePoint > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + C0323b.i(codePoint));
        }
        v vVarE3 = e1(4);
        byte[] bArr3 = vVarE3.data;
        int i3 = vVarE3.limit;
        bArr3[i3] = (byte) ((codePoint >> 18) | 240);
        bArr3[i3 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
        bArr3[i3 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
        bArr3[i3 + 3] = (byte) ((codePoint & 63) | 128);
        vVarE3.limit = i3 + 4;
        a1(getSize() + 4);
        return this;
    }

    @Override // Eb.A
    public B timeout() {
        return B.e;
    }

    public String toString() {
        return c1().toString();
    }

    @Override // Eb.f
    public long u(y sink) throws IOException {
        C1346t.f(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.R0(this, size);
        }
        return size;
    }

    public long w0(byte b2, long fromIndex, long toIndex) {
        v vVar;
        int i;
        long size = 0;
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("size=" + getSize() + " fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        if (toIndex > getSize()) {
            toIndex = getSize();
        }
        if (fromIndex == toIndex || (vVar = this.head) == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                vVar = vVar.prev;
                C1346t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            while (size < toIndex) {
                byte[] bArr = vVar.data;
                int iMin = (int) Math.min(vVar.limit, (((long) vVar.pos) + toIndex) - size);
                i = (int) ((((long) vVar.pos) + fromIndex) - size);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                size += (long) (vVar.limit - vVar.pos);
                vVar = vVar.next;
                C1346t.c(vVar);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j = ((long) (vVar.limit - vVar.pos)) + size;
            if (j > fromIndex) {
                break;
            }
            vVar = vVar.next;
            C1346t.c(vVar);
            size = j;
        }
        while (size < toIndex) {
            byte[] bArr2 = vVar.data;
            int iMin2 = (int) Math.min(vVar.limit, (((long) vVar.pos) + toIndex) - size);
            i = (int) ((((long) vVar.pos) + fromIndex) - size);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            size += (long) (vVar.limit - vVar.pos);
            vVar = vVar.next;
            C1346t.c(vVar);
            fromIndex = size;
        }
        return -1L;
        return ((long) (i - vVar.pos)) + size;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) throws IOException {
        C1346t.f(source, "source");
        int iRemaining = source.remaining();
        int i = iRemaining;
        while (i > 0) {
            v vVarE1 = e1(1);
            int iMin = Math.min(i, 8192 - vVarE1.limit);
            source.get(vVarE1.data, vVarE1.limit, iMin);
            i -= iMin;
            vVarE1.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // Eb.f
    public long z(g bytes) throws IOException {
        C1346t.f(bytes, "bytes");
        return E0(bytes, 0L);
    }

    /* JADX INFO: renamed from: Eb.d$b */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Eb/d$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "Lza/G;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C0325d.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C0325d.this.getSize() > 0) {
                return C0325d.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C0325d.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            C1346t.f(sink, "sink");
            return C0325d.this.L0(sink, offset, byteCount);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // Eb.A
    public long read(C0325d sink, long byteCount) {
        C1346t.f(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (byteCount > getSize()) {
            byteCount = getSize();
        }
        sink.R0(this, byteCount);
        return byteCount;
    }

    @Override // Eb.f, Eb.e
    public C0325d b() {
        return this;
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // Eb.e, Eb.y, java.io.Flushable
    public void flush() {
    }

    @Override // Eb.f
    public C0325d p() {
        return this;
    }
}

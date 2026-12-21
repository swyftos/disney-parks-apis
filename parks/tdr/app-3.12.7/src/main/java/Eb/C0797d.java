package Eb;

import Ua.C1878d;
import com.disney.id.android.Guest;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Eb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002£\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010)J\u000f\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010 J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020*2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020=H\u0016¢\u0006\u0004\bH\u0010?J\u0017\u0010J\u001a\u00020=2\u0006\u0010I\u001a\u00020\u000fH\u0016¢\u0006\u0004\bJ\u0010AJ\u000f\u0010K\u001a\u00020*H\u0016¢\u0006\u0004\bK\u0010,J\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020L2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010:\u001a\u00020LH\u0016¢\u0006\u0004\bQ\u0010RJ'\u0010S\u001a\u00020*2\u0006\u0010:\u001a\u00020L2\u0006\u0010\u001c\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020*2\u0006\u0010:\u001a\u00020UH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0011¢\u0006\u0004\bX\u0010\u0006J\u0017\u0010Y\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bY\u0010\u0013J\u0017\u0010[\u001a\u00020\u00002\u0006\u0010Z\u001a\u000200H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=H\u0016¢\u0006\u0004\b^\u0010_J'\u0010b\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=2\u0006\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020*H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00002\u0006\u0010d\u001a\u00020*H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bg\u0010hJ/\u0010i\u001a\u00020\u00002\u0006\u0010]\u001a\u00020=2\u0006\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020*2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00002\u0006\u0010k\u001a\u00020LH\u0016¢\u0006\u0004\bl\u0010mJ'\u0010n\u001a\u00020\u00002\u0006\u0010k\u001a\u00020L2\u0006\u0010\u001c\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*H\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020*2\u0006\u0010k\u001a\u00020UH\u0016¢\u0006\u0004\bp\u0010WJ\u0017\u0010r\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00020\u00002\u0006\u0010k\u001a\u00020q2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u00002\u0006\u0010v\u001a\u00020*H\u0016¢\u0006\u0004\bw\u0010fJ\u0017\u0010y\u001a\u00020\u00002\u0006\u0010x\u001a\u00020*H\u0016¢\u0006\u0004\by\u0010fJ\u0017\u0010{\u001a\u00020\u00002\u0006\u0010z\u001a\u00020*H\u0016¢\u0006\u0004\b{\u0010fJ\u0017\u0010|\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u000fH\u0016¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u000fH\u0016¢\u0006\u0004\b~\u0010}J\u001b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0006\u0010\u007f\u001a\u00020*H\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\"\u0010\u0083\u0001\u001a\u00020\u00112\u0006\u0010k\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010V\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0005\bV\u0010\u0085\u0001J,\u0010\u0088\u0001\u001a\u00020\u000f2\u0006\u0010v\u001a\u00020!2\u0007\u0010\u0086\u0001\u001a\u00020\u000f2\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u000f2\u0007\u0010\u008a\u0001\u001a\u000200H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J$\u0010\u008d\u0001\u001a\u00020\u000f2\u0007\u0010\u008a\u0001\u001a\u0002002\u0007\u0010\u0086\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\u000f2\u0007\u0010\u008f\u0001\u001a\u000200H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u008c\u0001J$\u0010\u0091\u0001\u001a\u00020\u000f2\u0007\u0010\u008f\u0001\u001a\u0002002\u0007\u0010\u0086\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u008e\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0006J\u0011\u0010\u0093\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u000eJ\u0011\u0010\u0094\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0094\u0001\u0010\u0006J\u0013\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001f\u0010\u009a\u0001\u001a\u00020\f2\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0096\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020*H\u0016¢\u0006\u0005\b\u009c\u0001\u0010,J\u0011\u0010\u009d\u0001\u001a\u00020=H\u0016¢\u0006\u0005\b\u009d\u0001\u0010?J\u000f\u0010\u009e\u0001\u001a\u00020\u0000¢\u0006\u0005\b\u009e\u0001\u0010\bJ\u0011\u0010\u009f\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\bJ\u000f\u0010 \u0001\u001a\u000200¢\u0006\u0005\b \u0001\u00102J\u0018\u0010¡\u0001\u001a\u0002002\u0006\u0010\u0010\u001a\u00020*¢\u0006\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R/\u0010ª\u0001\u001a\u00020\u000f2\u0007\u0010¦\u0001\u001a\u00020\u000f8G@@X\u0086\u000e¢\u0006\u0015\n\u0005\bv\u0010§\u0001\u001a\u0005\b¨\u0001\u0010 \"\u0005\b©\u0001\u0010\u0013R\u0015\u0010«\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\b¨\u0006¬\u0001"}, d2 = {"LEb/d;", "LEb/f;", "LEb/e;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "q", "()LEb/d;", "Ljava/io/OutputStream;", "H0", "()Ljava/io/OutputStream;", "", "u0", "()Z", "", "byteCount", "Lza/G;", "g0", "(J)V", "f", "(J)Z", "peek", "()LEb/f;", "Ljava/io/InputStream;", "U0", "()Ljava/io/InputStream;", "out", "offset", "c0", "(LEb/d;JJ)LEb/d;", "X", "()J", "", "readByte", "()B", "pos", "m0", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "V0", "N0", "T0", "LEb/g;", "J0", "()LEb/g;", "l0", "(J)LEb/g;", "LEb/q;", "options", "C", "(LEb/q;)I", "LEb/y;", "sink", "v", "(LEb/y;)J", "", "X0", "()Ljava/lang/String;", "Y0", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "E0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "W0", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "V", "limit", "F", "Z0", "", "r0", "()[B", "Y", "(J)[B", "M0", "([B)V", "L0", "([BII)I", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "U", "l", "byteString", "f1", "(LEb/g;)LEb/d;", "string", "q1", "(Ljava/lang/String;)LEb/d;", "beginIndex", "endIndex", "r1", "(Ljava/lang/String;II)LEb/d;", "codePoint", "s1", "(I)LEb/d;", "p1", "(Ljava/lang/String;Ljava/nio/charset/Charset;)LEb/d;", "o1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)LEb/d;", "source", "h1", "([B)LEb/d;", "i1", "([BII)LEb/d;", "write", "LEb/A;", "k0", "(LEb/A;)J", "g1", "(LEb/A;J)LEb/d;", "b", "j1", "s", "n1", "i", "m1", "k1", "(J)LEb/d;", "l1", "minimumCapacity", "LEb/v;", "e1", "(I)LEb/v;", "R0", "(LEb/d;J)V", "(LEb/d;J)J", "fromIndex", "toIndex", "t0", "(BJJ)J", "bytes", "B", "(LEb/g;)J", "y0", "(LEb/g;J)J", "targetBytes", "t", "G0", "flush", "isOpen", "close", "LEb/B;", "timeout", "()LEb/B;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "b0", "W", "c1", "d1", "(I)LEb/g;", "a", "LEb/v;", "head", "<set-?>", "J", "b1", "a1", "size", "buffer", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C0797d implements f, e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public v head;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: Eb.d$a */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"LEb/d$a;", "Ljava/io/Closeable;", "<init>", "()V", "Lza/G;", "close", "LEb/d;", "a", "LEb/d;", "buffer", "LEb/v;", "b", "LEb/v;", "getSegment$okio", "()LEb/v;", "(LEb/v;)V", "segment", "", "c", "J", "offset", "", "d", "[B", Guest.DATA, "", "e", "I", "start", "f", "end", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public C0797d buffer;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private v segment;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public byte[] data;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public long offset = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public int start = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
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
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Eb/d$c", "Ljava/io/OutputStream;", "", "b", "Lza/G;", "write", "(I)V", "", Guest.DATA, "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C0797d.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b10) {
            C0797d.this.v0(b10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            C4448t.f(data, "data");
            C0797d.this.F0(data, offset, byteCount);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    @Override // Eb.f
    public long B(g bytes) throws IOException {
        C4448t.f(bytes, "bytes");
        return y0(bytes, 0L);
    }

    @Override // Eb.f
    public int C(q options) throws EOFException {
        C4448t.f(options, "options");
        int iE = Fb.a.e(this, options, false, 2, null);
        if (iE == -1) {
            return -1;
        }
        l(options.getByteStrings()[iE].x());
        return iE;
    }

    @Override // Eb.f
    public String E0(Charset charset) {
        C4448t.f(charset, "charset");
        return W0(this.size, charset);
    }

    @Override // Eb.f
    public String F(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j10 = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jT0 = t0((byte) 10, 0L, j10);
        if (jT0 != -1) {
            return Fb.a.c(this, jT0);
        }
        if (j10 < getSize() && m0(j10 - 1) == 13 && m0(j10) == 10) {
            return Fb.a.c(this, j10);
        }
        C0797d c0797d = new C0797d();
        c0(c0797d, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + c0797d.J0().o() + (char) 8230);
    }

    public long G0(g targetBytes, long fromIndex) {
        int i10;
        int i11;
        C4448t.f(targetBytes, "targetBytes");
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
                C4448t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            if (targetBytes.x() == 2) {
                byte bJ = targetBytes.j(0);
                byte bJ2 = targetBytes.j(1);
                while (size < getSize()) {
                    byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
                    i10 = (int) ((((long) vVar.pos) + fromIndex) - size);
                    int i12 = vVar.limit;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (vVar.limit - vVar.pos);
                            vVar = vVar.next;
                            C4448t.c(vVar);
                            fromIndex = size;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bJ || b10 == bJ2) {
                                i11 = vVar.pos;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrP = targetBytes.p();
                while (size < getSize()) {
                    byte[] bArr2 = vVar.com.disney.id.android.Guest.DATA java.lang.String;
                    i10 = (int) ((((long) vVar.pos) + fromIndex) - size);
                    int i13 = vVar.limit;
                    while (true) {
                        if (i10 < i13) {
                            byte b11 = bArr2[i10];
                            int length = bArrP.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b11 == bArrP[i14]) {
                                    i11 = vVar.pos;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            size += (long) (vVar.limit - vVar.pos);
                            vVar = vVar.next;
                            C4448t.c(vVar);
                            fromIndex = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (vVar.limit - vVar.pos)) + size;
            if (j10 > fromIndex) {
                break;
            }
            vVar = vVar.next;
            C4448t.c(vVar);
            size = j10;
        }
        if (targetBytes.x() == 2) {
            byte bJ3 = targetBytes.j(0);
            byte bJ4 = targetBytes.j(1);
            while (size < getSize()) {
                byte[] bArr3 = vVar.com.disney.id.android.Guest.DATA java.lang.String;
                i10 = (int) ((((long) vVar.pos) + fromIndex) - size);
                int i15 = vVar.limit;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (vVar.limit - vVar.pos);
                        vVar = vVar.next;
                        C4448t.c(vVar);
                        fromIndex = size;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bJ3 || b12 == bJ4) {
                            i11 = vVar.pos;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrP2 = targetBytes.p();
            while (size < getSize()) {
                byte[] bArr4 = vVar.com.disney.id.android.Guest.DATA java.lang.String;
                i10 = (int) ((((long) vVar.pos) + fromIndex) - size);
                int i16 = vVar.limit;
                while (true) {
                    if (i10 < i16) {
                        byte b13 = bArr4[i10];
                        int length2 = bArrP2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b13 == bArrP2[i17]) {
                                i11 = vVar.pos;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        size += (long) (vVar.limit - vVar.pos);
                        vVar = vVar.next;
                        C4448t.c(vVar);
                        fromIndex = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    public OutputStream H0() {
        return new c();
    }

    @Override // Eb.f
    public g J0() {
        return l0(getSize());
    }

    public int L0(byte[] sink, int offset, int byteCount) {
        C4448t.f(sink, "sink");
        C0795b.b(sink.length, offset, byteCount);
        v vVar = this.head;
        if (vVar == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, vVar.limit - vVar.pos);
        byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
        int i10 = vVar.pos;
        C4416j.e(bArr, sink, offset, i10, i10 + iMin);
        vVar.pos += iMin;
        a1(getSize() - ((long) iMin));
        if (vVar.pos == vVar.limit) {
            this.head = vVar.b();
            w.b(vVar);
        }
        return iMin;
    }

    public void M0(byte[] sink) throws EOFException {
        C4448t.f(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int iL0 = L0(sink, i10, sink.length - i10);
            if (iL0 == -1) {
                throw new EOFException();
            }
            i10 += iL0;
        }
    }

    public int N0() throws EOFException {
        return C0795b.f(readInt());
    }

    @Override // Eb.y
    public void R0(C0797d source, long byteCount) {
        v vVar;
        C4448t.f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        C0795b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            v vVar2 = source.head;
            C4448t.c(vVar2);
            int i10 = vVar2.limit;
            v vVar3 = source.head;
            C4448t.c(vVar3);
            if (byteCount < i10 - vVar3.pos) {
                v vVar4 = this.head;
                if (vVar4 != null) {
                    C4448t.c(vVar4);
                    vVar = vVar4.prev;
                } else {
                    vVar = null;
                }
                if (vVar != null && vVar.owner) {
                    if ((((long) vVar.limit) + byteCount) - ((long) (vVar.shared ? 0 : vVar.pos)) <= 8192) {
                        v vVar5 = source.head;
                        C4448t.c(vVar5);
                        vVar5.f(vVar, (int) byteCount);
                        source.a1(source.getSize() - byteCount);
                        a1(getSize() + byteCount);
                        return;
                    }
                }
                v vVar6 = source.head;
                C4448t.c(vVar6);
                source.head = vVar6.e((int) byteCount);
            }
            v vVar7 = source.head;
            C4448t.c(vVar7);
            long j10 = vVar7.limit - vVar7.pos;
            source.head = vVar7.b();
            v vVar8 = this.head;
            if (vVar8 == null) {
                this.head = vVar7;
                vVar7.prev = vVar7;
                vVar7.next = vVar7;
            } else {
                C4448t.c(vVar8);
                v vVar9 = vVar8.prev;
                C4448t.c(vVar9);
                vVar9.c(vVar7).a();
            }
            source.a1(source.getSize() - j10);
            a1(getSize() + j10);
            byteCount -= j10;
        }
    }

    @Override // Eb.f
    public long T0() throws EOFException {
        int i10;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            v vVar = this.head;
            C4448t.c(vVar);
            byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
            int i12 = vVar.pos;
            int i13 = vVar.limit;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C0795b.h(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new C0797d().I0(j10).v0(b10).X0());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.head = vVar.b();
                w.b(vVar);
            } else {
                vVar.pos = i12;
            }
            if (z10) {
                break;
            }
        } while (this.head != null);
        a1(getSize() - ((long) i11));
        return j10;
    }

    public final void U() throws EOFException {
        l(getSize());
    }

    @Override // Eb.f
    public InputStream U0() {
        return new b();
    }

    @Override // Eb.f
    public String V() throws EOFException {
        return F(Long.MAX_VALUE);
    }

    public short V0() throws EOFException {
        return C0795b.g(readShort());
    }

    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public C0797d clone() {
        return b0();
    }

    public String W0(long byteCount, Charset charset) throws EOFException {
        C4448t.f(charset, "charset");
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
        C4448t.c(vVar);
        int i10 = vVar.pos;
        if (((long) i10) + byteCount > vVar.limit) {
            return new String(Y(byteCount), charset);
        }
        int i11 = (int) byteCount;
        String str = new String(vVar.com.disney.id.android.Guest.DATA java.lang.String, i10, i11, charset);
        int i12 = vVar.pos + i11;
        vVar.pos = i12;
        this.size -= byteCount;
        if (i12 == vVar.limit) {
            this.head = vVar.b();
            w.b(vVar);
        }
        return str;
    }

    public final long X() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        v vVar = this.head;
        C4448t.c(vVar);
        v vVar2 = vVar.prev;
        C4448t.c(vVar2);
        int i10 = vVar2.limit;
        return (i10 >= 8192 || !vVar2.owner) ? size : size - ((long) (i10 - vVar2.pos));
    }

    public String X0() {
        return W0(this.size, C1878d.UTF_8);
    }

    @Override // Eb.f
    public byte[] Y(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        M0(bArr);
        return bArr;
    }

    public String Y0(long byteCount) throws EOFException {
        return W0(byteCount, C1878d.UTF_8);
    }

    public int Z0() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (getSize() == 0) {
            throw new EOFException();
        }
        byte bM0 = m0(0L);
        if ((bM0 & 128) == 0) {
            i10 = bM0 & 127;
            i12 = 0;
            i11 = 1;
        } else if ((bM0 & 224) == 192) {
            i10 = bM0 & 31;
            i11 = 2;
            i12 = 128;
        } else if ((bM0 & 240) == 224) {
            i10 = bM0 & 15;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((bM0 & 248) != 240) {
                l(1L);
                return 65533;
            }
            i10 = bM0 & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (getSize() < j10) {
            throw new EOFException("size < " + i11 + ": " + getSize() + " (to read code point prefixed 0x" + C0795b.h(bM0) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte bM1 = m0(j11);
            if ((bM1 & 192) != 128) {
                l(j11);
                return 65533;
            }
            i10 = (i10 << 6) | (bM1 & 63);
        }
        l(j10);
        if (i10 > 1114111) {
            return 65533;
        }
        if ((55296 > i10 || i10 >= 57344) && i10 >= i12) {
            return i10;
        }
        return 65533;
    }

    public final void a1(long j10) {
        this.size = j10;
    }

    public final C0797d b0() {
        C0797d c0797d = new C0797d();
        if (getSize() == 0) {
            return c0797d;
        }
        v vVar = this.head;
        C4448t.c(vVar);
        v vVarD = vVar.d();
        c0797d.head = vVarD;
        vVarD.prev = vVarD;
        vVarD.next = vVarD;
        for (v vVar2 = vVar.next; vVar2 != vVar; vVar2 = vVar2.next) {
            v vVar3 = vVarD.prev;
            C4448t.c(vVar3);
            C4448t.c(vVar2);
            vVar3.c(vVar2.d());
        }
        c0797d.a1(getSize());
        return c0797d;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final C0797d c0(C0797d out, long offset, long byteCount) {
        C4448t.f(out, "out");
        long j10 = offset;
        C0795b.b(getSize(), j10, byteCount);
        if (byteCount != 0) {
            out.a1(out.getSize() + byteCount);
            v vVar = this.head;
            while (true) {
                C4448t.c(vVar);
                int i10 = vVar.limit;
                int i11 = vVar.pos;
                if (j10 < i10 - i11) {
                    break;
                }
                j10 -= (long) (i10 - i11);
                vVar = vVar.next;
            }
            v vVar2 = vVar;
            long j11 = byteCount;
            while (j11 > 0) {
                C4448t.c(vVar2);
                v vVarD = vVar2.d();
                int i12 = vVarD.pos + ((int) j10);
                vVarD.pos = i12;
                vVarD.limit = Math.min(i12 + ((int) j11), vVarD.limit);
                v vVar3 = out.head;
                if (vVar3 == null) {
                    vVarD.prev = vVarD;
                    vVarD.next = vVarD;
                    out.head = vVarD;
                } else {
                    C4448t.c(vVar3);
                    v vVar4 = vVar3.prev;
                    C4448t.c(vVar4);
                    vVar4.c(vVarD);
                }
                j11 -= (long) (vVarD.limit - vVarD.pos);
                vVar2 = vVar2.next;
                j10 = 0;
            }
        }
        return this;
    }

    public final g c1() {
        if (getSize() <= 2147483647L) {
            return d1((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    public final g d1(int byteCount) {
        if (byteCount == 0) {
            return g.f1911e;
        }
        C0795b.b(getSize(), 0L, byteCount);
        v vVar = this.head;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < byteCount) {
            C4448t.c(vVar);
            int i13 = vVar.limit;
            int i14 = vVar.pos;
            if (i13 == i14) {
                throw new AssertionError("s.limit == s.pos");
            }
            i11 += i13 - i14;
            i12++;
            vVar = vVar.next;
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        v vVar2 = this.head;
        int i15 = 0;
        while (i10 < byteCount) {
            C4448t.c(vVar2);
            bArr[i15] = vVar2.com.disney.id.android.Guest.DATA java.lang.String;
            i10 += vVar2.limit - vVar2.pos;
            iArr[i15] = Math.min(i10, byteCount);
            iArr[i15 + i12] = vVar2.pos;
            vVar2.shared = true;
            i15++;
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
            C4448t.c(vVar);
            v vVar2 = vVar.prev;
            C4448t.c(vVar2);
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
        if (!(other instanceof C0797d)) {
            return false;
        }
        C0797d c0797d = (C0797d) other;
        if (getSize() != c0797d.getSize()) {
            return false;
        }
        if (getSize() == 0) {
            return true;
        }
        v vVar = this.head;
        C4448t.c(vVar);
        v vVar2 = c0797d.head;
        C4448t.c(vVar2);
        int i10 = vVar.pos;
        int i11 = vVar2.pos;
        long j10 = 0;
        while (j10 < getSize()) {
            long jMin = Math.min(vVar.limit - i10, vVar2.limit - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (vVar.com.disney.id.android.Guest.DATA java.lang.String[i10] != vVar2.com.disney.id.android.Guest.DATA java.lang.String[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == vVar.limit) {
                vVar = vVar.next;
                C4448t.c(vVar);
                i10 = vVar.pos;
            }
            if (i11 == vVar2.limit) {
                vVar2 = vVar2.next;
                C4448t.c(vVar2);
                i11 = vVar2.pos;
            }
            j10 += jMin;
        }
        return true;
    }

    @Override // Eb.f
    public boolean f(long byteCount) {
        return this.size >= byteCount;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public C0797d z(g byteString) {
        C4448t.f(byteString, "byteString");
        byteString.D(this, 0, byteString.x());
        return this;
    }

    @Override // Eb.f
    public void g0(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    public C0797d g1(A source, long byteCount) throws IOException {
        C4448t.f(source, "source");
        while (byteCount > 0) {
            long j10 = source.read(this, byteCount);
            if (j10 == -1) {
                throw new EOFException();
            }
            byteCount -= j10;
        }
        return this;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C0797d a0(byte[] source) {
        C4448t.f(source, "source");
        return F0(source, 0, source.length);
    }

    public int hashCode() {
        v vVar = this.head;
        if (vVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = vVar.limit;
            for (int i12 = vVar.pos; i12 < i11; i12++) {
                i10 = (i10 * 31) + vVar.com.disney.id.android.Guest.DATA java.lang.String[i12];
            }
            vVar = vVar.next;
            C4448t.c(vVar);
        } while (vVar != this.head);
        return i10;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public C0797d F0(byte[] source, int offset, int byteCount) {
        C4448t.f(source, "source");
        long j10 = byteCount;
        C0795b.b(source.length, offset, j10);
        int i10 = byteCount + offset;
        while (offset < i10) {
            v vVarE1 = e1(1);
            int iMin = Math.min(i10 - offset, 8192 - vVarE1.limit);
            int i11 = offset + iMin;
            C4416j.e(source, vVarE1.com.disney.id.android.Guest.DATA java.lang.String, vVarE1.limit, offset, i11);
            vVarE1.limit += iMin;
            offset = i11;
        }
        a1(getSize() + j10);
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public C0797d v0(int b10) {
        v vVarE1 = e1(1);
        byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
        int i10 = vVarE1.limit;
        vVarE1.limit = i10 + 1;
        bArr[i10] = (byte) b10;
        a1(getSize() + 1);
        return this;
    }

    @Override // Eb.e
    public long k0(A source) throws IOException {
        C4448t.f(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public C0797d h0(long v10) {
        boolean z10;
        if (v10 == 0) {
            return v0(48);
        }
        int i10 = 1;
        if (v10 < 0) {
            v10 = -v10;
            if (v10 < 0) {
                return M("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (v10 < 100000000) {
            if (v10 < 10000) {
                if (v10 >= 100) {
                    i10 = v10 < 1000 ? 3 : 4;
                } else if (v10 >= 10) {
                    i10 = 2;
                }
            } else if (v10 < 1000000) {
                i10 = v10 < 100000 ? 5 : 6;
            } else {
                i10 = v10 < 10000000 ? 7 : 8;
            }
        } else if (v10 < 1000000000000L) {
            if (v10 < 10000000000L) {
                i10 = v10 < 1000000000 ? 9 : 10;
            } else {
                i10 = v10 < 100000000000L ? 11 : 12;
            }
        } else if (v10 < 1000000000000000L) {
            if (v10 < 10000000000000L) {
                i10 = 13;
            } else {
                i10 = v10 < 100000000000000L ? 14 : 15;
            }
        } else if (v10 < 100000000000000000L) {
            i10 = v10 < 10000000000000000L ? 16 : 17;
        } else {
            i10 = v10 < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i10++;
        }
        v vVarE1 = e1(i10);
        byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
        int i11 = vVarE1.limit + i10;
        while (v10 != 0) {
            long j10 = 10;
            i11--;
            bArr[i11] = Fb.a.a()[(int) (v10 % j10)];
            v10 /= j10;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        vVarE1.limit += i10;
        a1(getSize() + ((long) i10));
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
            long j10 = iMin;
            a1(getSize() - j10);
            byteCount -= j10;
            int i10 = vVar.pos + iMin;
            vVar.pos = i10;
            if (i10 == vVar.limit) {
                this.head = vVar.b();
                w.b(vVar);
            }
        }
    }

    @Override // Eb.f
    public g l0(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < 4096) {
            return new g(Y(byteCount));
        }
        g gVarD1 = d1((int) byteCount);
        l(byteCount);
        return gVarD1;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public C0797d I0(long v10) {
        if (v10 == 0) {
            return v0(48);
        }
        long j10 = (v10 >>> 1) | v10;
        long j11 = j10 | (j10 >>> 2);
        long j12 = j11 | (j11 >>> 4);
        long j13 = j12 | (j12 >>> 8);
        long j14 = j13 | (j13 >>> 16);
        long j15 = j14 | (j14 >>> 32);
        long j16 = j15 - ((j15 >>> 1) & 6148914691236517205L);
        long j17 = ((j16 >>> 2) & 3689348814741910323L) + (j16 & 3689348814741910323L);
        long j18 = ((j17 >>> 4) + j17) & 1085102592571150095L;
        long j19 = j18 + (j18 >>> 8);
        long j20 = j19 + (j19 >>> 16);
        int i10 = (int) ((((j20 & 63) + ((j20 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        v vVarE1 = e1(i10);
        byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
        int i11 = vVarE1.limit;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = Fb.a.a()[(int) (15 & v10)];
            v10 >>>= 4;
        }
        vVarE1.limit += i10;
        a1(getSize() + ((long) i10));
        return this;
    }

    public final byte m0(long pos) {
        C0795b.b(getSize(), pos, 1L);
        v vVar = this.head;
        if (vVar == null) {
            C4448t.c(null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                vVar = vVar.prev;
                C4448t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            C4448t.c(vVar);
            return vVar.com.disney.id.android.Guest.DATA java.lang.String[(int) ((((long) vVar.pos) + pos) - size)];
        }
        long j10 = 0;
        while (true) {
            long j11 = ((long) (vVar.limit - vVar.pos)) + j10;
            if (j11 > pos) {
                C4448t.c(vVar);
                return vVar.com.disney.id.android.Guest.DATA java.lang.String[(int) ((((long) vVar.pos) + pos) - j10)];
            }
            vVar = vVar.next;
            C4448t.c(vVar);
            j10 = j11;
        }
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public C0797d w(int i10) {
        v vVarE1 = e1(4);
        byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
        int i11 = vVarE1.limit;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        vVarE1.limit = i11 + 4;
        a1(getSize() + 4);
        return this;
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public C0797d p0(int s10) {
        v vVarE1 = e1(2);
        byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
        int i10 = vVarE1.limit;
        bArr[i10] = (byte) ((s10 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (s10 & 255);
        vVarE1.limit = i10 + 2;
        a1(getSize() + 2);
        return this;
    }

    public C0797d o1(String string, int beginIndex, int endIndex, Charset charset) {
        C4448t.f(string, "string");
        C4448t.f(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (C4448t.a(charset, C1878d.UTF_8)) {
            return P(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        C4448t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        C4448t.e(bytes, "this as java.lang.String).getBytes(charset)");
        return F0(bytes, 0, bytes.length);
    }

    public C0797d p1(String string, Charset charset) {
        C4448t.f(string, "string");
        C4448t.f(charset, "charset");
        return o1(string, 0, string.length(), charset);
    }

    @Override // Eb.f
    public f peek() {
        return n.b(new s(this));
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C0797d M(String string) {
        C4448t.f(string, "string");
        return P(string, 0, string.length());
    }

    @Override // Eb.f
    public byte[] r0() {
        return Y(getSize());
    }

    @Override // Eb.e
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C0797d P(String string, int beginIndex, int endIndex) {
        char cCharAt;
        C4448t.f(string, "string");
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
                byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
                int i10 = vVarE1.limit - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i10);
                int i11 = beginIndex + 1;
                bArr[beginIndex + i10] = (byte) cCharAt2;
                while (true) {
                    beginIndex = i11;
                    if (beginIndex >= iMin || (cCharAt = string.charAt(beginIndex)) >= 128) {
                        break;
                    }
                    i11 = beginIndex + 1;
                    bArr[beginIndex + i10] = (byte) cCharAt;
                }
                int i12 = vVarE1.limit;
                int i13 = (i10 + beginIndex) - i12;
                vVarE1.limit = i12 + i13;
                a1(getSize() + ((long) i13));
            } else {
                if (cCharAt2 < 2048) {
                    v vVarE2 = e1(2);
                    byte[] bArr2 = vVarE2.com.disney.id.android.Guest.DATA java.lang.String;
                    int i14 = vVarE2.limit;
                    bArr2[i14] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i14 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    vVarE2.limit = i14 + 2;
                    a1(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    v vVarE3 = e1(3);
                    byte[] bArr3 = vVarE3.com.disney.id.android.Guest.DATA java.lang.String;
                    int i15 = vVarE3.limit;
                    bArr3[i15] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i15 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i15 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    vVarE3.limit = i15 + 3;
                    a1(getSize() + 3);
                } else {
                    int i16 = beginIndex + 1;
                    char cCharAt3 = i16 < endIndex ? string.charAt(i16) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        v0(63);
                        beginIndex = i16;
                    } else {
                        int i17 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        v vVarE4 = e1(4);
                        byte[] bArr4 = vVarE4.com.disney.id.android.Guest.DATA java.lang.String;
                        int i18 = vVarE4.limit;
                        bArr4[i18] = (byte) ((i17 >> 18) | 240);
                        bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                        bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                        bArr4[i18 + 3] = (byte) ((i17 & 63) | 128);
                        vVarE4.limit = i18 + 4;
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
        C4448t.f(sink, "sink");
        v vVar = this.head;
        if (vVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), vVar.limit - vVar.pos);
        sink.put(vVar.com.disney.id.android.Guest.DATA java.lang.String, vVar.pos, iMin);
        int i10 = vVar.pos + iMin;
        vVar.pos = i10;
        this.size -= (long) iMin;
        if (i10 == vVar.limit) {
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
        C4448t.c(vVar);
        int i10 = vVar.pos;
        int i11 = vVar.limit;
        int i12 = i10 + 1;
        byte b10 = vVar.com.disney.id.android.Guest.DATA java.lang.String[i10];
        a1(getSize() - 1);
        if (i12 != i11) {
            vVar.pos = i12;
            return b10;
        }
        this.head = vVar.b();
        w.b(vVar);
        return b10;
    }

    @Override // Eb.f
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        v vVar = this.head;
        C4448t.c(vVar);
        int i10 = vVar.pos;
        int i11 = vVar.limit;
        if (i11 - i10 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        a1(getSize() - 4);
        if (i14 != i11) {
            vVar.pos = i14;
            return i15;
        }
        this.head = vVar.b();
        w.b(vVar);
        return i15;
    }

    @Override // Eb.f
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        v vVar = this.head;
        C4448t.c(vVar);
        int i10 = vVar.pos;
        int i11 = vVar.limit;
        if (i11 - i10 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        a1(getSize() - 2);
        if (i14 == i11) {
            this.head = vVar.b();
            w.b(vVar);
        } else {
            vVar.pos = i14;
        }
        return (short) i15;
    }

    public C0797d s1(int codePoint) {
        if (codePoint < 128) {
            v0(codePoint);
            return this;
        }
        if (codePoint < 2048) {
            v vVarE1 = e1(2);
            byte[] bArr = vVarE1.com.disney.id.android.Guest.DATA java.lang.String;
            int i10 = vVarE1.limit;
            bArr[i10] = (byte) ((codePoint >> 6) | 192);
            bArr[i10 + 1] = (byte) ((codePoint & 63) | 128);
            vVarE1.limit = i10 + 2;
            a1(getSize() + 2);
            return this;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            v0(63);
            return this;
        }
        if (codePoint < 65536) {
            v vVarE2 = e1(3);
            byte[] bArr2 = vVarE2.com.disney.id.android.Guest.DATA java.lang.String;
            int i11 = vVarE2.limit;
            bArr2[i11] = (byte) ((codePoint >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr2[i11 + 2] = (byte) ((codePoint & 63) | 128);
            vVarE2.limit = i11 + 3;
            a1(getSize() + 3);
            return this;
        }
        if (codePoint > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + C0795b.i(codePoint));
        }
        v vVarE3 = e1(4);
        byte[] bArr3 = vVarE3.com.disney.id.android.Guest.DATA java.lang.String;
        int i12 = vVarE3.limit;
        bArr3[i12] = (byte) ((codePoint >> 18) | 240);
        bArr3[i12 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
        bArr3[i12 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
        bArr3[i12 + 3] = (byte) ((codePoint & 63) | 128);
        vVarE3.limit = i12 + 4;
        a1(getSize() + 4);
        return this;
    }

    @Override // Eb.f
    public long t(g targetBytes) {
        C4448t.f(targetBytes, "targetBytes");
        return G0(targetBytes, 0L);
    }

    public long t0(byte b10, long fromIndex, long toIndex) {
        v vVar;
        int i10;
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
                C4448t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            while (size < toIndex) {
                byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
                int iMin = (int) Math.min(vVar.limit, (((long) vVar.pos) + toIndex) - size);
                i10 = (int) ((((long) vVar.pos) + fromIndex) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (vVar.limit - vVar.pos);
                vVar = vVar.next;
                C4448t.c(vVar);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (vVar.limit - vVar.pos)) + size;
            if (j10 > fromIndex) {
                break;
            }
            vVar = vVar.next;
            C4448t.c(vVar);
            size = j10;
        }
        while (size < toIndex) {
            byte[] bArr2 = vVar.com.disney.id.android.Guest.DATA java.lang.String;
            int iMin2 = (int) Math.min(vVar.limit, (((long) vVar.pos) + toIndex) - size);
            i10 = (int) ((((long) vVar.pos) + fromIndex) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (vVar.limit - vVar.pos);
            vVar = vVar.next;
            C4448t.c(vVar);
            fromIndex = size;
        }
        return -1L;
        return ((long) (i10 - vVar.pos)) + size;
    }

    @Override // Eb.A
    public B timeout() {
        return B.f1879e;
    }

    public String toString() {
        return c1().toString();
    }

    @Override // Eb.f
    public boolean u0() {
        return this.size == 0;
    }

    @Override // Eb.f
    public long v(y sink) throws IOException {
        C4448t.f(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.R0(this, size);
        }
        return size;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) throws IOException {
        C4448t.f(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            v vVarE1 = e1(1);
            int iMin = Math.min(i10, 8192 - vVarE1.limit);
            source.get(vVarE1.com.disney.id.android.Guest.DATA java.lang.String, vVarE1.limit, iMin);
            i10 -= iMin;
            vVarE1.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    public long y0(g bytes, long fromIndex) throws IOException {
        int i10;
        long j10 = fromIndex;
        C4448t.f(bytes, "bytes");
        if (bytes.x() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        v vVar = this.head;
        if (vVar == null) {
            return -1L;
        }
        if (getSize() - j10 < j10) {
            size = getSize();
            while (size > j10) {
                vVar = vVar.prev;
                C4448t.c(vVar);
                size -= (long) (vVar.limit - vVar.pos);
            }
            byte[] bArrP = bytes.p();
            byte b10 = bArrP[0];
            int iX = bytes.x();
            long size2 = (getSize() - ((long) iX)) + 1;
            while (size < size2) {
                byte[] bArr = vVar.com.disney.id.android.Guest.DATA java.lang.String;
                int iMin = (int) Math.min(vVar.limit, (((long) vVar.pos) + size2) - size);
                i10 = (int) ((((long) vVar.pos) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10 || !Fb.a.b(vVar, i10 + 1, bArrP, 1, iX)) {
                        i10++;
                    }
                }
                size += (long) (vVar.limit - vVar.pos);
                vVar = vVar.next;
                C4448t.c(vVar);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (vVar.limit - vVar.pos)) + size;
            if (j11 > j10) {
                break;
            }
            vVar = vVar.next;
            C4448t.c(vVar);
            size = j11;
        }
        byte[] bArrP2 = bytes.p();
        byte b11 = bArrP2[0];
        int iX2 = bytes.x();
        long size3 = (getSize() - ((long) iX2)) + 1;
        while (size < size3) {
            byte[] bArr2 = vVar.com.disney.id.android.Guest.DATA java.lang.String;
            long j12 = size3;
            int iMin2 = (int) Math.min(vVar.limit, (((long) vVar.pos) + size3) - size);
            i10 = (int) ((((long) vVar.pos) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] == b11 && Fb.a.b(vVar, i10 + 1, bArrP2, 1, iX2)) {
                }
                i10++;
            }
            size += (long) (vVar.limit - vVar.pos);
            vVar = vVar.next;
            C4448t.c(vVar);
            size3 = j12;
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - vVar.pos)) + size;
    }

    /* JADX INFO: renamed from: Eb.d$b */
    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Eb/d$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "Lza/G;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C0797d.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C0797d.this.getSize() > 0) {
                return C0797d.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C0797d.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            C4448t.f(sink, "sink");
            return C0797d.this.L0(sink, offset, byteCount);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // Eb.A
    public long read(C0797d sink, long byteCount) {
        C4448t.f(sink, "sink");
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
    public C0797d b() {
        return this;
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // Eb.e, Eb.y, java.io.Flushable
    public void flush() {
    }

    @Override // Eb.f
    public C0797d q() {
        return this;
    }
}

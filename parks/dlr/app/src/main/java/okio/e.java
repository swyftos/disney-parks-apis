package okio;

import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002·\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010#J\u000f\u00101\u001a\u00020*H\u0016¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020-H\u0016¢\u0006\u0004\b2\u0010/J\u000f\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u0010#J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010#J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010#J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u0002062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020-2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00102\u0006\u0010?\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020E2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020E2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020E2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020EH\u0016¢\u0006\u0004\bP\u0010GJ\u0017\u0010R\u001a\u00020E2\u0006\u0010Q\u001a\u00020\u0010H\u0016¢\u0006\u0004\bR\u0010IJ\u000f\u0010S\u001a\u00020-H\u0016¢\u0006\u0004\bS\u0010/J\u000f\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020T2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u00122\u0006\u0010?\u001a\u00020TH\u0016¢\u0006\u0004\bY\u0010ZJ'\u0010[\u001a\u00020-2\u0006\u0010?\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010[\u001a\u00020-2\u0006\u0010?\u001a\u00020]H\u0016¢\u0006\u0004\b[\u0010^J\r\u0010_\u001a\u00020\u0012¢\u0006\u0004\b_\u0010\u0006J\u0017\u0010`\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b`\u0010\u0014J\u0017\u0010b\u001a\u00020\u00002\u0006\u0010a\u001a\u000206H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00002\u0006\u0010d\u001a\u00020EH\u0016¢\u0006\u0004\be\u0010fJ'\u0010i\u001a\u00020\u00002\u0006\u0010d\u001a\u00020E2\u0006\u0010g\u001a\u00020-2\u0006\u0010h\u001a\u00020-H\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00002\u0006\u0010k\u001a\u00020-H\u0016¢\u0006\u0004\bl\u0010mJ\u001f\u0010n\u001a\u00020\u00002\u0006\u0010d\u001a\u00020E2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bn\u0010oJ/\u0010p\u001a\u00020\u00002\u0006\u0010d\u001a\u00020E2\u0006\u0010g\u001a\u00020-2\u0006\u0010h\u001a\u00020-2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020\u00002\u0006\u0010r\u001a\u00020TH\u0016¢\u0006\u0004\bs\u0010tJ'\u0010u\u001a\u00020\u00002\u0006\u0010r\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-H\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020-2\u0006\u0010r\u001a\u00020]H\u0016¢\u0006\u0004\bw\u0010^J\u0017\u0010y\u001a\u00020\u00102\u0006\u0010r\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zJ\u001f\u0010{\u001a\u00020\u00002\u0006\u0010r\u001a\u00020x2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\u00002\u0006\u0010_\u001a\u00020-H\u0016¢\u0006\u0004\b}\u0010mJ\u0017\u0010\u007f\u001a\u00020\u00002\u0006\u0010~\u001a\u00020-H\u0016¢\u0006\u0004\b\u007f\u0010mJ\u001a\u0010\u0081\u0001\u001a\u00020\u00002\u0007\u0010\u0080\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b\u0081\u0001\u0010mJ\u001a\u0010\u0082\u0001\u001a\u00020\u00002\u0007\u0010\u0080\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b\u0082\u0001\u0010mJ\u001b\u0010\u0084\u0001\u001a\u00020\u00002\u0007\u0010\u0083\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00002\u0007\u0010\u0083\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0083\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0085\u0001J\u001c\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u0088\u0001\u001a\u00020-H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001f\u0010w\u001a\u00020\u00122\u0006\u0010r\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bw\u0010AJ \u0010[\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0005\b[\u0010\u008c\u0001J#\u0010\u008e\u0001\u001a\u00020\u00102\u0006\u0010_\u001a\u00020$2\u0007\u0010\u008d\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J,\u0010\u0091\u0001\u001a\u00020\u00102\u0006\u0010_\u001a\u00020$2\u0007\u0010\u008d\u0001\u001a\u00020\u00102\u0007\u0010\u0090\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J$\u0010\u0096\u0001\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u0002062\u0007\u0010\u008d\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J-\u0010\u0098\u0001\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u0002062\u0007\u0010\u008d\u0001\u001a\u00020\u00102\u0007\u0010\u0090\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001b\u0010\u009b\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u0095\u0001J$\u0010\u009c\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u0002062\u0007\u0010\u008d\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u0097\u0001J#\u0010\u009d\u0001\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J4\u0010 \u0001\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u0002062\u0007\u0010\u009f\u0001\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¢\u0001\u0010\u0006J\u0011\u0010£\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b£\u0001\u0010\u000fJ\u0011\u0010¤\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¤\u0001\u0010\u0006J\u0013\u0010¦\u0001\u001a\u00030¥\u0001H\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001f\u0010ª\u0001\u001a\u00020\r2\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0096\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0011\u0010¬\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b¬\u0001\u0010/J\u0011\u0010\u00ad\u0001\u001a\u00020EH\u0016¢\u0006\u0005\b\u00ad\u0001\u0010GJ\u000f\u0010®\u0001\u001a\u00020\u0000¢\u0006\u0005\b®\u0001\u0010\bJ\u0011\u0010¯\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b¯\u0001\u0010\bJ\u000f\u0010°\u0001\u001a\u000206¢\u0006\u0005\b°\u0001\u00108J\u0018\u0010±\u0001\u001a\u0002062\u0006\u0010\u0011\u001a\u00020-¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001f\u0010µ\u0001\u001a\u00030³\u00012\n\b\u0002\u0010´\u0001\u001a\u00030³\u0001H\u0007¢\u0006\u0006\bµ\u0001\u0010¶\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R/\u0010¼\u0001\u001a\u00020\u00102\u0007\u0010º\u0001\u001a\u00020\u00108\u0007@@X\u0086\u000e¢\u0006\u0015\n\u0005\b_\u0010»\u0001\u001a\u0005\b¼\u0001\u0010#\"\u0005\b½\u0001\u0010\u0014R\u0016\u0010¿\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010\b¨\u0006À\u0001"}, d2 = {"Lokio/e;", "Lokio/BufferedSource;", "Lokio/f;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "F0", "()Lokio/e;", "Ljava/io/OutputStream;", "d2", "()Ljava/io/OutputStream;", "O", "", "D1", "()Z", "", "byteCount", "", "w1", "(J)V", "request", "(J)Z", "peek", "()Lokio/BufferedSource;", "Ljava/io/InputStream;", "e2", "()Ljava/io/InputStream;", "out", "offset", "K", "(Lokio/e;JJ)Lokio/e;", "v1", "(Ljava/io/OutputStream;J)Lokio/e;", "u", "()J", "", "readByte", "()B", "pos", "P", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "readLong", "E", "V1", "G", "I1", "C0", "Lokio/g;", "l0", "()Lokio/g;", "M", "(J)Lokio/g;", "Lokio/e0;", "options", "g2", "(Lokio/e0;)I", "sink", "R0", "(Lokio/e;J)V", "Lokio/o0;", "x0", "(Lokio/o0;)J", "", "q0", "()Ljava/lang/String;", "L", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "f0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "r0", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "o1", "limit", "W0", "h0", "", "R", "()[B", "p0", "(J)[B", "readFully", "([B)V", "read", "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "b", "skip", "byteString", "K0", "(Lokio/g;)Lokio/e;", "string", "A1", "(Ljava/lang/String;)Lokio/e;", "beginIndex", "endIndex", "B1", "(Ljava/lang/String;II)Lokio/e;", "codePoint", OlciNewRelicUtils.OLCI_ERROR_TYPE_E1, "(I)Lokio/e;", "t1", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/e;", "r1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/e;", "source", "P0", "([B)Lokio/e;", "S0", "([BII)Lokio/e;", "write", "Lokio/q0;", "k1", "(Lokio/q0;)J", "N0", "(Lokio/q0;J)Lokio/e;", "V0", "s", "q1", "i", "m1", "n1", "v", "p1", "(J)Lokio/e;", "c1", "l1", "minimumCapacity", "Lokio/l0;", "J0", "(I)Lokio/l0;", "(Lokio/e;J)J", "fromIndex", "Q", "(BJ)J", "toIndex", "V", "(BJJ)J", "bytes", "x", "(Lokio/g;)J", "W", "(Lokio/g;J)J", "F1", "(Lokio/g;JJ)J", "targetBytes", "y", "Y", "A", "(JLokio/g;)Z", "bytesOffset", "b0", "(JLokio/g;II)Z", "flush", "isOpen", "close", "Lokio/r0;", "timeout", "()Lokio/r0;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "w", "n", "z0", "A0", "(I)Lokio/g;", "Lokio/e$a;", "unsafeCursor", "d0", "(Lokio/e$a;)Lokio/e$a;", "a", "Lokio/l0;", "head", "value", "J", "size", "v0", "getBuffer", "buffer", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BufferedSource.kt\nokio/internal/-BufferedSource\n*L\n1#1,649:1\n88#2:650\n85#2:683\n85#2:685\n73#2:745\n73#2:771\n82#2:810\n76#2:821\n88#2:1014\n73#2:1029\n85#2:1133\n242#3,32:651\n277#3,10:686\n290#3,18:696\n412#3,2:714\n110#3:716\n414#3:717\n112#3,18:718\n311#3,9:736\n320#3,15:746\n338#3,10:761\n348#3,3:772\n346#3,25:775\n374#3,10:800\n384#3:811\n382#3,9:812\n391#3,7:822\n389#3,20:829\n652#3,60:849\n715#3,56:909\n773#3:965\n776#3:966\n777#3,6:968\n787#3,7:974\n797#3,6:984\n805#3,5:990\n837#3,6:995\n847#3:1001\n848#3,11:1003\n859#3,5:1015\n868#3,9:1020\n878#3,61:1030\n603#3:1091\n606#3:1092\n607#3,5:1094\n614#3:1099\n617#3,7:1100\n626#3,20:1107\n418#3:1127\n421#3,5:1128\n426#3,10:1134\n437#3,7:1144\n442#3,2:1151\n943#3:1153\n944#3,87:1155\n1034#3,48:1242\n573#3:1290\n580#3,21:1291\n1085#3,7:1312\n1095#3,7:1319\n1105#3,4:1326\n1112#3,8:1330\n1123#3,10:1338\n1136#3,14:1348\n447#3,35:1362\n513#3,40:1397\n556#3:1437\n558#3,13:1439\n1153#3:1452\n1204#3:1453\n1205#3,39:1455\n1246#3,2:1494\n1248#3,4:1497\n1255#3,3:1501\n1259#3,4:1505\n110#3:1509\n1263#3,22:1510\n112#3,18:1532\n1338#3,2:1550\n1341#3:1553\n110#3:1554\n1342#3,50:1555\n112#3,18:1605\n1401#3,12:1623\n1416#3,32:1635\n1451#3,12:1667\n1466#3,18:1679\n1488#3:1697\n1489#3:1699\n1494#3,34:1700\n1#4:684\n1#4:967\n1#4:1002\n1#4:1093\n1#4:1154\n1#4:1438\n1#4:1454\n1#4:1496\n1#4:1504\n1#4:1552\n1#4:1698\n26#5,3:981\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:650\n197#1:683\n235#1:685\n261#1:745\n264#1:771\n267#1:810\n267#1:821\n337#1:1014\n340#1:1029\n376#1:1133\n181#1:651,32\n252#1:686,10\n255#1:696,18\n258#1:714,2\n258#1:716\n258#1:717\n258#1:718,18\n261#1:736,9\n261#1:746,15\n264#1:761,10\n264#1:772,3\n264#1:775,25\n267#1:800,10\n267#1:811\n267#1:812,9\n267#1:822,7\n267#1:829,20\n279#1:849,60\n282#1:909,56\n284#1:965\n287#1:966\n287#1:968,6\n289#1:974,7\n294#1:984,6\n297#1:990,5\n331#1:995,6\n337#1:1001\n337#1:1003,11\n337#1:1015,5\n340#1:1020,9\n340#1:1030,61\n342#1:1091\n345#1:1092\n345#1:1094,5\n347#1:1099\n350#1:1100,7\n353#1:1107,20\n373#1:1127\n376#1:1128,5\n376#1:1134,10\n378#1:1144,7\n381#1:1151,2\n386#1:1153\n386#1:1155,87\n389#1:1242,48\n412#1:1290\n418#1:1291,21\n439#1:1312,7\n443#1:1319,7\n445#1:1326,4\n447#1:1330,8\n451#1:1338,10\n455#1:1348,14\n459#1:1362,35\n462#1:1397,40\n465#1:1437\n465#1:1439,13\n467#1:1452\n467#1:1453\n467#1:1455,39\n469#1:1494,2\n469#1:1497,4\n480#1:1501,3\n480#1:1505,4\n480#1:1509\n480#1:1510,22\n480#1:1532,18\n496#1:1550,2\n496#1:1553\n496#1:1554\n496#1:1555,50\n496#1:1605,18\n506#1:1623,12\n576#1:1635,32\n578#1:1667,12\n586#1:1679,18\n594#1:1697\n594#1:1699\n596#1:1700,34\n287#1:967\n337#1:1002\n345#1:1093\n386#1:1154\n465#1:1438\n467#1:1454\n469#1:1496\n480#1:1504\n496#1:1552\n594#1:1698\n291#1:981,3\n*E\n"})
public final class e implements BufferedSource, f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public l0 head;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long size;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lokio/e$a;", "Ljava/io/Closeable;", "<init>", "()V", "", "n", "()I", "", "offset", "u", "(J)I", "newSize", "q", "(J)J", "", "close", "Lokio/e;", "a", "Lokio/e;", "buffer", "", "b", "Z", "readWrite", "Lokio/l0;", "c", "Lokio/l0;", "()Lokio/l0;", "w", "(Lokio/l0;)V", "segment", "d", "J", "", "e", "[B", "data", "f", "I", "start", "g", "end", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,649:1\n1549#2:650\n1550#2:652\n1554#2:653\n1555#2,68:655\n1626#2:723\n1627#2,32:725\n1659#2,18:758\n1680#2:776\n1681#2,18:778\n1703#2:796\n1705#2,7:798\n1#3:651\n1#3:654\n1#3:724\n1#3:777\n1#3:797\n85#4:757\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n636#1:650\n636#1:652\n638#1:653\n638#1:655,68\n640#1:723\n640#1:725,32\n640#1:758,18\n642#1:776\n642#1:778,18\n645#1:796\n645#1:798,7\n636#1:651\n638#1:654\n640#1:724\n642#1:777\n645#1:797\n640#1:757\n*E\n"})
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @JvmField
        @Nullable
        public e buffer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @JvmField
        public boolean readWrite;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private l0 segment;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @JvmField
        @Nullable
        public byte[] data;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @JvmField
        public long offset = -1;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @JvmField
        public int start = -1;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @JvmField
        public int end = -1;

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final l0 getSegment() {
            return this.segment;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            w(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final int n() {
            long j = this.offset;
            e eVar = this.buffer;
            Intrinsics.checkNotNull(eVar);
            if (j == eVar.getSize()) {
                throw new IllegalStateException("no more bytes");
            }
            long j2 = this.offset;
            return u(j2 == -1 ? 0L : j2 + ((long) (this.end - this.start)));
        }

        public final long q(long newSize) {
            e eVar = this.buffer;
            if (eVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = eVar.getSize();
            if (newSize <= size) {
                if (newSize < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + newSize).toString());
                }
                long j = size - newSize;
                while (j > 0) {
                    l0 l0Var = eVar.head;
                    Intrinsics.checkNotNull(l0Var);
                    l0 l0Var2 = l0Var.prev;
                    Intrinsics.checkNotNull(l0Var2);
                    int i = l0Var2.limit;
                    long j2 = i - l0Var2.pos;
                    if (j2 > j) {
                        l0Var2.limit = i - ((int) j);
                        break;
                    }
                    eVar.head = l0Var2.b();
                    m0.b(l0Var2);
                    j -= j2;
                }
                w(null);
                this.offset = newSize;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (newSize > size) {
                long j3 = newSize - size;
                boolean z = true;
                while (j3 > 0) {
                    l0 l0VarJ0 = eVar.J0(1);
                    int iMin = (int) Math.min(j3, 8192 - l0VarJ0.limit);
                    l0VarJ0.limit += iMin;
                    j3 -= (long) iMin;
                    if (z) {
                        w(l0VarJ0);
                        this.offset = size;
                        this.data = l0VarJ0.data;
                        int i2 = l0VarJ0.limit;
                        this.start = i2 - iMin;
                        this.end = i2;
                        z = false;
                    }
                }
            }
            eVar.v0(newSize);
            return size;
        }

        public final int u(long offset) {
            l0 l0VarC;
            e eVar = this.buffer;
            if (eVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (offset < -1 || offset > eVar.getSize()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + offset + " > size=" + eVar.getSize());
            }
            if (offset == -1 || offset == eVar.getSize()) {
                w(null);
                this.offset = offset;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            long size = eVar.getSize();
            l0 segment = eVar.head;
            long j = 0;
            if (getSegment() != null) {
                long j2 = this.offset;
                int i = this.start;
                l0 segment2 = getSegment();
                Intrinsics.checkNotNull(segment2);
                long j3 = j2 - ((long) (i - segment2.pos));
                if (j3 > offset) {
                    l0VarC = segment;
                    segment = getSegment();
                    size = j3;
                } else {
                    l0VarC = getSegment();
                    j = j3;
                }
            } else {
                l0VarC = segment;
            }
            if (size - offset > offset - j) {
                while (true) {
                    Intrinsics.checkNotNull(l0VarC);
                    int i2 = l0VarC.limit;
                    int i3 = l0VarC.pos;
                    if (offset < ((long) (i2 - i3)) + j) {
                        break;
                    }
                    j += (long) (i2 - i3);
                    l0VarC = l0VarC.next;
                }
            } else {
                while (size > offset) {
                    Intrinsics.checkNotNull(segment);
                    segment = segment.prev;
                    Intrinsics.checkNotNull(segment);
                    size -= (long) (segment.limit - segment.pos);
                }
                j = size;
                l0VarC = segment;
            }
            if (this.readWrite) {
                Intrinsics.checkNotNull(l0VarC);
                if (l0VarC.shared) {
                    l0 l0VarF = l0VarC.f();
                    if (eVar.head == l0VarC) {
                        eVar.head = l0VarF;
                    }
                    l0VarC = l0VarC.c(l0VarF);
                    l0 l0Var = l0VarC.prev;
                    Intrinsics.checkNotNull(l0Var);
                    l0Var.b();
                }
            }
            w(l0VarC);
            this.offset = offset;
            Intrinsics.checkNotNull(l0VarC);
            this.data = l0VarC.data;
            int i4 = l0VarC.pos + ((int) (offset - j));
            this.start = i4;
            int i5 = l0VarC.limit;
            this.end = i5;
            return i5 - i4;
        }

        public final void w(@Nullable l0 l0Var) {
            this.segment = l0Var;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"okio/e$c", "Ljava/io/OutputStream;", "", "b", "", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b) {
            e.this.writeByte(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(data, "data");
            e.this.write(data, offset, byteCount);
        }
    }

    public static /* synthetic */ a j0(e eVar, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = okio.b.d();
        }
        return eVar.d0(aVar);
    }

    public static /* synthetic */ e y1(e eVar, OutputStream outputStream, long j, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            j = eVar.size;
        }
        return eVar.v1(outputStream, j);
    }

    @Override // okio.BufferedSource
    public boolean A(long offset, @NotNull g bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return b0(offset, bytes, 0, bytes.size());
    }

    @NotNull
    public final g A0(int byteCount) {
        if (byteCount == 0) {
            return g.e;
        }
        okio.b.b(getSize(), 0L, byteCount);
        l0 l0Var = this.head;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < byteCount) {
            Intrinsics.checkNotNull(l0Var);
            int i4 = l0Var.limit;
            int i5 = l0Var.pos;
            if (i4 == i5) {
                throw new AssertionError("s.limit == s.pos");
            }
            i2 += i4 - i5;
            i3++;
            l0Var = l0Var.next;
        }
        byte[][] bArr = new byte[i3][];
        int[] iArr = new int[i3 * 2];
        l0 l0Var2 = this.head;
        int i6 = 0;
        while (i < byteCount) {
            Intrinsics.checkNotNull(l0Var2);
            bArr[i6] = l0Var2.data;
            i += l0Var2.limit - l0Var2.pos;
            iArr[i6] = Math.min(i, byteCount);
            iArr[i6 + i3] = l0Var2.pos;
            l0Var2.shared = true;
            i6++;
            l0Var2 = l0Var2.next;
        }
        return new n0(bArr, iArr);
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public e e1(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return C(string, 0, string.length());
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public e C(@NotNull String string, int beginIndex, int endIndex) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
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
                l0 l0VarJ0 = J0(1);
                byte[] bArr = l0VarJ0.data;
                int i = l0VarJ0.limit - beginIndex;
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
                int i3 = l0VarJ0.limit;
                int i4 = (i + beginIndex) - i3;
                l0VarJ0.limit = i3 + i4;
                v0(getSize() + ((long) i4));
            } else {
                if (cCharAt2 < 2048) {
                    l0 l0VarJ1 = J0(2);
                    byte[] bArr2 = l0VarJ1.data;
                    int i5 = l0VarJ1.limit;
                    bArr2[i5] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i5 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    l0VarJ1.limit = i5 + 2;
                    v0(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    l0 l0VarJ2 = J0(3);
                    byte[] bArr3 = l0VarJ2.data;
                    int i6 = l0VarJ2.limit;
                    bArr3[i6] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i6 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i6 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    l0VarJ2.limit = i6 + 3;
                    v0(getSize() + 3);
                } else {
                    int i7 = beginIndex + 1;
                    char cCharAt3 = i7 < endIndex ? string.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        beginIndex = i7;
                    } else {
                        int i8 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        l0 l0VarJ3 = J0(4);
                        byte[] bArr4 = l0VarJ3.data;
                        int i9 = l0VarJ3.limit;
                        bArr4[i9] = (byte) ((i8 >> 18) | 240);
                        bArr4[i9 + 1] = (byte) (((i8 >> 12) & 63) | 128);
                        bArr4[i9 + 2] = (byte) (((i8 >> 6) & 63) | 128);
                        bArr4[i9 + 3] = (byte) ((i8 & 63) | 128);
                        l0VarJ3.limit = i9 + 4;
                        v0(getSize() + 4);
                        beginIndex += 2;
                    }
                }
                beginIndex++;
            }
        }
        return this;
    }

    @Override // okio.BufferedSource
    public long C0() throws EOFException {
        int i;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            l0 l0Var = this.head;
            Intrinsics.checkNotNull(l0Var);
            byte[] bArr = l0Var.data;
            int i3 = l0Var.pos;
            int i4 = l0Var.limit;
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
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + okio.b.k(b2));
                    }
                    i = b2 - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new e().i0(j).writeByte(b2).q0());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.head = l0Var.b();
                m0.b(l0Var);
            } else {
                l0Var.pos = i3;
            }
            if (z) {
                break;
            }
        } while (this.head != null);
        v0(getSize() - ((long) i2));
        return j;
    }

    @Override // okio.BufferedSource
    public boolean D1() {
        return this.size == 0;
    }

    @Override // okio.BufferedSource
    public short E() throws EOFException {
        return okio.b.j(readShort());
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: E1, reason: merged with bridge method [inline-methods] */
    public e H0(int codePoint) {
        if (codePoint < 128) {
            writeByte(codePoint);
            return this;
        }
        if (codePoint < 2048) {
            l0 l0VarJ0 = J0(2);
            byte[] bArr = l0VarJ0.data;
            int i = l0VarJ0.limit;
            bArr[i] = (byte) ((codePoint >> 6) | 192);
            bArr[i + 1] = (byte) ((codePoint & 63) | 128);
            l0VarJ0.limit = i + 2;
            v0(getSize() + 2);
            return this;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            writeByte(63);
            return this;
        }
        if (codePoint < 65536) {
            l0 l0VarJ1 = J0(3);
            byte[] bArr2 = l0VarJ1.data;
            int i2 = l0VarJ1.limit;
            bArr2[i2] = (byte) ((codePoint >> 12) | 224);
            bArr2[i2 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr2[i2 + 2] = (byte) ((codePoint & 63) | 128);
            l0VarJ1.limit = i2 + 3;
            v0(getSize() + 3);
            return this;
        }
        if (codePoint > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + okio.b.l(codePoint));
        }
        l0 l0VarJ2 = J0(4);
        byte[] bArr3 = l0VarJ2.data;
        int i3 = l0VarJ2.limit;
        bArr3[i3] = (byte) ((codePoint >> 18) | 240);
        bArr3[i3 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
        bArr3[i3 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
        bArr3[i3 + 3] = (byte) ((codePoint & 63) | 128);
        l0VarJ2.limit = i3 + 4;
        v0(getSize() + 4);
        return this;
    }

    @Override // okio.BufferedSource
    @NotNull
    public e F0() {
        return this;
    }

    @Override // okio.BufferedSource
    public long F1(@NotNull g bytes, long fromIndex, long toIndex) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return on0.a.c(this, bytes, fromIndex, toIndex, 0, 0, 24, null);
    }

    @Override // okio.BufferedSource
    public long G() throws EOFException {
        return okio.b.i(readLong());
    }

    @Override // okio.BufferedSource
    public long I1() throws EOFException {
        long j;
        byte b2;
        long j2 = 0;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            l0 l0Var = this.head;
            Intrinsics.checkNotNull(l0Var);
            byte[] bArr = l0Var.data;
            int i2 = l0Var.pos;
            int i3 = l0Var.limit;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b2 = bArr[i2];
                if (b2 >= 48 && b2 <= 57) {
                    int i4 = 48 - b2;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b2 != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.head = l0Var.b();
                m0.b(l0Var);
            } else {
                l0Var.pos = i2;
            }
            if (z2 || this.head == null) {
                v0(getSize() - ((long) i));
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (getSize() == j) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + okio.b.k(P(j)));
            }
            j2 = j;
        }
        e eVarWriteByte = new e().J(j3).writeByte(b2);
        if (!z) {
            eVarWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + eVarWriteByte.q0());
    }

    @NotNull
    public final l0 J0(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        l0 l0Var = this.head;
        if (l0Var != null) {
            Intrinsics.checkNotNull(l0Var);
            l0 l0Var2 = l0Var.prev;
            Intrinsics.checkNotNull(l0Var2);
            return (l0Var2.limit + minimumCapacity > 8192 || !l0Var2.owner) ? l0Var2.c(m0.c()) : l0Var2;
        }
        l0 l0VarC = m0.c();
        this.head = l0VarC;
        l0VarC.prev = l0VarC;
        l0VarC.next = l0VarC;
        return l0VarC;
    }

    @NotNull
    public final e K(@NotNull e out, long offset, long byteCount) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j = offset;
        okio.b.b(getSize(), j, byteCount);
        if (byteCount != 0) {
            out.v0(out.getSize() + byteCount);
            l0 l0Var = this.head;
            while (true) {
                Intrinsics.checkNotNull(l0Var);
                int i = l0Var.limit;
                int i2 = l0Var.pos;
                if (j < i - i2) {
                    break;
                }
                j -= (long) (i - i2);
                l0Var = l0Var.next;
            }
            l0 l0Var2 = l0Var;
            long j2 = byteCount;
            while (j2 > 0) {
                Intrinsics.checkNotNull(l0Var2);
                l0 l0VarD = l0Var2.d();
                int i3 = l0VarD.pos + ((int) j);
                l0VarD.pos = i3;
                l0VarD.limit = Math.min(i3 + ((int) j2), l0VarD.limit);
                l0 l0Var3 = out.head;
                if (l0Var3 == null) {
                    l0VarD.prev = l0VarD;
                    l0VarD.next = l0VarD;
                    out.head = l0VarD;
                } else {
                    Intrinsics.checkNotNull(l0Var3);
                    l0 l0Var4 = l0Var3.prev;
                    Intrinsics.checkNotNull(l0Var4);
                    l0Var4.c(l0VarD);
                }
                j2 -= (long) (l0VarD.limit - l0VarD.pos);
                l0Var2 = l0Var2.next;
                j = 0;
            }
        }
        return this;
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public e u0(@NotNull g byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.O(this, 0, byteString.size());
        return this;
    }

    @Override // okio.BufferedSource
    @NotNull
    public String L(long byteCount) throws EOFException {
        return r0(byteCount, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    @NotNull
    public g M(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < 4096) {
            return new g(p0(byteCount));
        }
        g gVarA0 = A0((int) byteCount);
        skip(byteCount);
        return gVarA0;
    }

    @NotNull
    public e N0(@NotNull q0 source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (byteCount > 0) {
            long j = source.read(this, byteCount);
            if (j == -1) {
                throw new EOFException();
            }
            byteCount -= j;
        }
        return this;
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public e T0() {
        return this;
    }

    @JvmName(name = "getByte")
    public final byte P(long pos) {
        okio.b.b(getSize(), pos, 1L);
        l0 l0Var = this.head;
        if (l0Var == null) {
            Intrinsics.checkNotNull((Object) null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                l0Var = l0Var.prev;
                Intrinsics.checkNotNull(l0Var);
                size -= (long) (l0Var.limit - l0Var.pos);
            }
            Intrinsics.checkNotNull(l0Var);
            return l0Var.data[(int) ((((long) l0Var.pos) + pos) - size)];
        }
        long j = 0;
        while (true) {
            long j2 = ((long) (l0Var.limit - l0Var.pos)) + j;
            if (j2 > pos) {
                Intrinsics.checkNotNull(l0Var);
                return l0Var.data[(int) ((((long) l0Var.pos) + pos) - j)];
            }
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
            j = j2;
        }
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public e write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    public long Q(byte b2, long fromIndex) {
        return V(b2, fromIndex, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    @NotNull
    public byte[] R() {
        return p0(getSize());
    }

    @Override // okio.BufferedSource
    public void R0(@NotNull e sink, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (getSize() >= byteCount) {
            sink.write(this, byteCount);
        } else {
            sink.write(this, getSize());
            throw new EOFException();
        }
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public e write(@NotNull byte[] source, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = byteCount;
        okio.b.b(source.length, offset, j);
        int i = byteCount + offset;
        while (offset < i) {
            l0 l0VarJ0 = J0(1);
            int iMin = Math.min(i - offset, 8192 - l0VarJ0.limit);
            int i2 = offset + iMin;
            ArraysKt.copyInto(source, l0VarJ0.data, l0VarJ0.limit, offset, i2);
            l0VarJ0.limit += iMin;
            offset = i2;
        }
        v0(getSize() + j);
        return this;
    }

    public long V(byte b2, long fromIndex, long toIndex) {
        l0 l0Var;
        int i;
        long size = 0;
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("size=" + getSize() + " fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        if (toIndex > getSize()) {
            toIndex = getSize();
        }
        if (fromIndex == toIndex || (l0Var = this.head) == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                l0Var = l0Var.prev;
                Intrinsics.checkNotNull(l0Var);
                size -= (long) (l0Var.limit - l0Var.pos);
            }
            while (size < toIndex) {
                byte[] bArr = l0Var.data;
                int iMin = (int) Math.min(l0Var.limit, (((long) l0Var.pos) + toIndex) - size);
                i = (int) ((((long) l0Var.pos) + fromIndex) - size);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                size += (long) (l0Var.limit - l0Var.pos);
                l0Var = l0Var.next;
                Intrinsics.checkNotNull(l0Var);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j = ((long) (l0Var.limit - l0Var.pos)) + size;
            if (j > fromIndex) {
                break;
            }
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
            size = j;
        }
        while (size < toIndex) {
            byte[] bArr2 = l0Var.data;
            int iMin2 = (int) Math.min(l0Var.limit, (((long) l0Var.pos) + toIndex) - size);
            i = (int) ((((long) l0Var.pos) + fromIndex) - size);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            size += (long) (l0Var.limit - l0Var.pos);
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
            fromIndex = size;
        }
        return -1L;
        return ((long) (i - l0Var.pos)) + size;
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public e writeByte(int b2) {
        l0 l0VarJ0 = J0(1);
        byte[] bArr = l0VarJ0.data;
        int i = l0VarJ0.limit;
        l0VarJ0.limit = i + 1;
        bArr[i] = (byte) b2;
        v0(getSize() + 1);
        return this;
    }

    @Override // okio.BufferedSource
    public int V1() throws EOFException {
        return okio.b.h(readInt());
    }

    public long W(@NotNull g bytes, long fromIndex) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return F1(bytes, fromIndex, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    @NotNull
    public String W0(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jV = V((byte) 10, 0L, j);
        if (jV != -1) {
            return on0.a.h(this, jV);
        }
        if (j < getSize() && P(j - 1) == 13 && P(j) == 10) {
            return on0.a.h(this, j);
        }
        e eVar = new e();
        K(eVar, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + eVar.l0().o() + (char) 8230);
    }

    public long Y(@NotNull g targetBytes, long fromIndex) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (fromIndex < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex).toString());
        }
        l0 l0Var = this.head;
        if (l0Var == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                l0Var = l0Var.prev;
                Intrinsics.checkNotNull(l0Var);
                size -= (long) (l0Var.limit - l0Var.pos);
            }
            if (targetBytes.size() == 2) {
                byte bH = targetBytes.h(0);
                byte bH2 = targetBytes.h(1);
                while (size < getSize()) {
                    byte[] bArr = l0Var.data;
                    i = (int) ((((long) l0Var.pos) + fromIndex) - size);
                    int i3 = l0Var.limit;
                    while (true) {
                        if (i >= i3) {
                            size += (long) (l0Var.limit - l0Var.pos);
                            l0Var = l0Var.next;
                            Intrinsics.checkNotNull(l0Var);
                            fromIndex = size;
                        } else {
                            byte b2 = bArr[i];
                            if (b2 == bH || b2 == bH2) {
                                i2 = l0Var.pos;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrS = targetBytes.s();
                while (size < getSize()) {
                    byte[] bArr2 = l0Var.data;
                    i = (int) ((((long) l0Var.pos) + fromIndex) - size);
                    int i4 = l0Var.limit;
                    while (true) {
                        if (i < i4) {
                            byte b3 = bArr2[i];
                            int length = bArrS.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    i++;
                                } else if (b3 == bArrS[i5]) {
                                    i2 = l0Var.pos;
                                } else {
                                    i5++;
                                }
                            }
                        } else {
                            size += (long) (l0Var.limit - l0Var.pos);
                            l0Var = l0Var.next;
                            Intrinsics.checkNotNull(l0Var);
                            fromIndex = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j = ((long) (l0Var.limit - l0Var.pos)) + size;
            if (j > fromIndex) {
                break;
            }
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
            size = j;
        }
        if (targetBytes.size() == 2) {
            byte bH3 = targetBytes.h(0);
            byte bH4 = targetBytes.h(1);
            while (size < getSize()) {
                byte[] bArr3 = l0Var.data;
                i = (int) ((((long) l0Var.pos) + fromIndex) - size);
                int i6 = l0Var.limit;
                while (true) {
                    if (i >= i6) {
                        size += (long) (l0Var.limit - l0Var.pos);
                        l0Var = l0Var.next;
                        Intrinsics.checkNotNull(l0Var);
                        fromIndex = size;
                    } else {
                        byte b4 = bArr3[i];
                        if (b4 == bH3 || b4 == bH4) {
                            i2 = l0Var.pos;
                        } else {
                            i++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrS2 = targetBytes.s();
            while (size < getSize()) {
                byte[] bArr4 = l0Var.data;
                i = (int) ((((long) l0Var.pos) + fromIndex) - size);
                int i7 = l0Var.limit;
                while (true) {
                    if (i < i7) {
                        byte b5 = bArr4[i];
                        int length2 = bArrS2.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length2) {
                                i++;
                            } else if (b5 == bArrS2[i8]) {
                                i2 = l0Var.pos;
                            } else {
                                i8++;
                            }
                        }
                    } else {
                        size += (long) (l0Var.limit - l0Var.pos);
                        l0Var = l0Var.next;
                        Intrinsics.checkNotNull(l0Var);
                        fromIndex = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + size;
    }

    public final void b() throws EOFException {
        skip(getSize());
    }

    public boolean b0(long offset, @NotNull g bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return byteCount >= 0 && offset >= 0 && ((long) byteCount) + offset <= getSize() && bytesOffset >= 0 && bytesOffset + byteCount <= bytes.size() && (byteCount == 0 || on0.a.b(this, bytes, offset, offset + 1, bytesOffset, byteCount) != -1);
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public e J(long v) {
        boolean z;
        if (v == 0) {
            return writeByte(48);
        }
        if (v < 0) {
            v = -v;
            if (v < 0) {
                return e1("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        int iE = on0.a.e(v);
        if (z) {
            iE++;
        }
        l0 l0VarJ0 = J0(iE);
        byte[] bArr = l0VarJ0.data;
        int i = l0VarJ0.limit + iE;
        while (v != 0) {
            long j = 10;
            i--;
            bArr[i] = on0.a.f()[(int) (v % j)];
            v /= j;
        }
        if (z) {
            bArr[i - 1] = 45;
        }
        l0VarJ0.limit += iE;
        v0(getSize() + ((long) iE));
        return this;
    }

    @Override // okio.q0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @JvmOverloads
    @NotNull
    public final a d0(@NotNull a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return on0.a.d(this, unsafeCursor);
    }

    @Override // okio.f
    @NotNull
    public OutputStream d2() {
        return new c();
    }

    @Override // okio.BufferedSource
    @NotNull
    public InputStream e2() {
        return new b();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        if (getSize() != eVar.getSize()) {
            return false;
        }
        if (getSize() == 0) {
            return true;
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        l0 l0Var2 = eVar.head;
        Intrinsics.checkNotNull(l0Var2);
        int i = l0Var.pos;
        int i2 = l0Var2.pos;
        long j = 0;
        while (j < getSize()) {
            long jMin = Math.min(l0Var.limit - i, l0Var2.limit - i2);
            long j2 = 0;
            while (j2 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (l0Var.data[i] != l0Var2.data[i2]) {
                    return false;
                }
                j2++;
                i = i3;
                i2 = i4;
            }
            if (i == l0Var.limit) {
                l0Var = l0Var.next;
                Intrinsics.checkNotNull(l0Var);
                i = l0Var.pos;
            }
            if (i2 == l0Var2.limit) {
                l0Var2 = l0Var2.next;
                Intrinsics.checkNotNull(l0Var2);
                i2 = l0Var2.pos;
            }
            j += jMin;
        }
        return true;
    }

    @Override // okio.BufferedSource
    @NotNull
    public String f0(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return r0(this.size, charset);
    }

    @Override // okio.f, okio.o0, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSource
    public int g2(@NotNull e0 options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iJ = on0.a.j(this, options, false, 2, null);
        if (iJ == -1) {
            return -1;
        }
        skip(options.getByteStrings()[iJ].size());
        return iJ;
    }

    @Override // okio.BufferedSource, okio.f
    @NotNull
    public e getBuffer() {
        return this;
    }

    @Override // okio.BufferedSource
    public int h0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (getSize() == 0) {
            throw new EOFException();
        }
        byte bP = P(0L);
        if ((bP & 128) == 0) {
            i = bP & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bP & 224) == 192) {
            i = bP & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bP & 240) == 224) {
            i = bP & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bP & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bP & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (getSize() < j) {
            throw new EOFException("size < " + i2 + ": " + getSize() + " (to read code point prefixed 0x" + okio.b.k(bP) + ')');
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bP2 = P(j2);
            if ((bP2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bP2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public int hashCode() {
        l0 l0Var = this.head;
        if (l0Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = l0Var.limit;
            for (int i3 = l0Var.pos; i3 < i2; i3++) {
                i = (i * 31) + l0Var.data[i3];
            }
            l0Var = l0Var.next;
            Intrinsics.checkNotNull(l0Var);
        } while (l0Var != this.head);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // okio.f
    public long k1(@NotNull q0 source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long j2 = source.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // okio.BufferedSource
    @NotNull
    public g l0() {
        return M(getSize());
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public e i0(long v) {
        if (v == 0) {
            return writeByte(48);
        }
        long j = (v >>> 1) | v;
        long j2 = j | (j >>> 2);
        long j3 = j2 | (j2 >>> 4);
        long j4 = j3 | (j3 >>> 8);
        long j5 = j4 | (j4 >>> 16);
        long j6 = j5 | (j5 >>> 32);
        long j7 = j6 - ((j6 >>> 1) & 6148914691236517205L);
        long j8 = ((j7 >>> 2) & 3689348814741910323L) + (j7 & 3689348814741910323L);
        long j9 = ((j8 >>> 4) + j8) & 1085102592571150095L;
        long j10 = j9 + (j9 >>> 8);
        long j11 = j10 + (j10 >>> 16);
        int i = (int) ((((j11 & 63) + ((j11 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        l0 l0VarJ0 = J0(i);
        byte[] bArr = l0VarJ0.data;
        int i2 = l0VarJ0.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = on0.a.f()[(int) (15 & v)];
            v >>>= 4;
        }
        l0VarJ0.limit += i;
        v0(getSize() + ((long) i));
        return this;
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public e writeInt(int i) {
        l0 l0VarJ0 = J0(4);
        byte[] bArr = l0VarJ0.data;
        int i2 = l0VarJ0.limit;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        l0VarJ0.limit = i2 + 4;
        v0(getSize() + 4);
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return w();
    }

    @NotNull
    public e n1(int i) {
        return writeInt(okio.b.h(i));
    }

    @Override // okio.BufferedSource
    @NotNull
    public String o1() throws EOFException {
        return W0(Long.MAX_VALUE);
    }

    @NotNull
    public byte[] p0(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        readFully(bArr);
        return bArr;
    }

    @NotNull
    public e p1(long v) {
        l0 l0VarJ0 = J0(8);
        byte[] bArr = l0VarJ0.data;
        int i = l0VarJ0.limit;
        bArr[i] = (byte) ((v >>> 56) & 255);
        bArr[i + 1] = (byte) ((v >>> 48) & 255);
        bArr[i + 2] = (byte) ((v >>> 40) & 255);
        bArr[i + 3] = (byte) ((v >>> 32) & 255);
        bArr[i + 4] = (byte) ((v >>> 24) & 255);
        bArr[i + 5] = (byte) ((v >>> 16) & 255);
        bArr[i + 6] = (byte) ((v >>> 8) & 255);
        bArr[i + 7] = (byte) (v & 255);
        l0VarJ0.limit = i + 8;
        v0(getSize() + 8);
        return this;
    }

    @Override // okio.BufferedSource
    @NotNull
    public BufferedSource peek() {
        return a0.c(new h0(this));
    }

    @Override // okio.BufferedSource
    @NotNull
    public String q0() {
        return r0(this.size, Charsets.UTF_8);
    }

    @Override // okio.f
    @NotNull
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public e writeShort(int s) {
        l0 l0VarJ0 = J0(2);
        byte[] bArr = l0VarJ0.data;
        int i = l0VarJ0.limit;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & 255);
        l0VarJ0.limit = i + 2;
        v0(getSize() + 2);
        return this;
    }

    @NotNull
    public String r0(long byteCount, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return "";
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        int i = l0Var.pos;
        if (((long) i) + byteCount > l0Var.limit) {
            return new String(p0(byteCount), charset);
        }
        int i2 = (int) byteCount;
        String str = new String(l0Var.data, i, i2, charset);
        int i3 = l0Var.pos + i2;
        l0Var.pos = i3;
        this.size -= byteCount;
        if (i3 == l0Var.limit) {
            this.head = l0Var.b();
            m0.b(l0Var);
        }
        return str;
    }

    @NotNull
    public e r1(@NotNull String string, int beginIndex, int endIndex, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return C(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        l0 l0Var = this.head;
        if (l0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), l0Var.limit - l0Var.pos);
        sink.put(l0Var.data, l0Var.pos, iMin);
        int i = l0Var.pos + iMin;
        l0Var.pos = i;
        this.size -= (long) iMin;
        if (i == l0Var.limit) {
            this.head = l0Var.b();
            m0.b(l0Var);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public byte readByte() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        int i = l0Var.pos;
        int i2 = l0Var.limit;
        int i3 = i + 1;
        byte b2 = l0Var.data[i];
        v0(getSize() - 1);
        if (i3 != i2) {
            l0Var.pos = i3;
            return b2;
        }
        this.head = l0Var.b();
        m0.b(l0Var);
        return b2;
    }

    @Override // okio.BufferedSource
    public void readFully(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i = 0;
        while (i < sink.length) {
            int i2 = read(sink, i, sink.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // okio.BufferedSource
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        int i = l0Var.pos;
        int i2 = l0Var.limit;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = l0Var.data;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        v0(getSize() - 4);
        if (i5 != i2) {
            l0Var.pos = i5;
            return i6;
        }
        this.head = l0Var.b();
        m0.b(l0Var);
        return i6;
    }

    @Override // okio.BufferedSource
    public long readLong() throws EOFException {
        if (getSize() < 8) {
            throw new EOFException();
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        int i = l0Var.pos;
        int i2 = l0Var.limit;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = l0Var.data;
        int i3 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        v0(getSize() - 8);
        if (i4 != i2) {
            l0Var.pos = i4;
            return j2;
        }
        this.head = l0Var.b();
        m0.b(l0Var);
        return j2;
    }

    @Override // okio.BufferedSource
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        int i = l0Var.pos;
        int i2 = l0Var.limit;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = l0Var.data;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        v0(getSize() - 2);
        if (i5 == i2) {
            this.head = l0Var.b();
            m0.b(l0Var);
        } else {
            l0Var.pos = i5;
        }
        return (short) i6;
    }

    @Override // okio.BufferedSource
    public boolean request(long byteCount) {
        return this.size >= byteCount;
    }

    @JvmName(name = "size")
    /* JADX INFO: renamed from: size, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // okio.BufferedSource
    public void skip(long byteCount) throws EOFException {
        while (byteCount > 0) {
            l0 l0Var = this.head;
            if (l0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, l0Var.limit - l0Var.pos);
            long j = iMin;
            v0(getSize() - j);
            byteCount -= j;
            int i = l0Var.pos + iMin;
            l0Var.pos = i;
            if (i == l0Var.limit) {
                this.head = l0Var.b();
                m0.b(l0Var);
            }
        }
    }

    @NotNull
    public e t1(@NotNull String string, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return r1(string, 0, string.length(), charset);
    }

    @Override // okio.q0
    @NotNull
    /* JADX INFO: renamed from: timeout */
    public r0 getA() {
        return r0.NONE;
    }

    @NotNull
    public String toString() {
        return z0().toString();
    }

    public final long u() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        l0 l0Var2 = l0Var.prev;
        Intrinsics.checkNotNull(l0Var2);
        int i = l0Var2.limit;
        return (i >= 8192 || !l0Var2.owner) ? size : size - ((long) (i - l0Var2.pos));
    }

    public final void v0(long j) {
        this.size = j;
    }

    @JvmOverloads
    @NotNull
    public final e v1(@NotNull OutputStream out, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        okio.b.b(this.size, 0L, byteCount);
        l0 l0Var = this.head;
        long j = byteCount;
        while (j > 0) {
            Intrinsics.checkNotNull(l0Var);
            int iMin = (int) Math.min(j, l0Var.limit - l0Var.pos);
            out.write(l0Var.data, l0Var.pos, iMin);
            int i = l0Var.pos + iMin;
            l0Var.pos = i;
            long j2 = iMin;
            this.size -= j2;
            j -= j2;
            if (i == l0Var.limit) {
                l0 l0VarB = l0Var.b();
                this.head = l0VarB;
                m0.b(l0Var);
                l0Var = l0VarB;
            }
        }
        return this;
    }

    @NotNull
    public final e w() {
        e eVar = new e();
        if (getSize() == 0) {
            return eVar;
        }
        l0 l0Var = this.head;
        Intrinsics.checkNotNull(l0Var);
        l0 l0VarD = l0Var.d();
        eVar.head = l0VarD;
        l0VarD.prev = l0VarD;
        l0VarD.next = l0VarD;
        for (l0 l0Var2 = l0Var.next; l0Var2 != l0Var; l0Var2 = l0Var2.next) {
            l0 l0Var3 = l0VarD.prev;
            Intrinsics.checkNotNull(l0Var3);
            Intrinsics.checkNotNull(l0Var2);
            l0Var3.c(l0Var2.d());
        }
        eVar.v0(getSize());
        return eVar;
    }

    @Override // okio.BufferedSource
    public void w1(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public long x(@NotNull g bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return W(bytes, 0L);
    }

    @Override // okio.BufferedSource
    public long x0(@NotNull o0 sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    @Override // okio.BufferedSource
    public long y(@NotNull g targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return Y(targetBytes, 0L);
    }

    @NotNull
    public final g z0() {
        if (getSize() <= 2147483647L) {
            return A0((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"okio/e$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,649:1\n73#2:650\n85#2:651\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n*L\n126#1:650\n136#1:651\n*E\n"})
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(e.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (e.this.getSize() > 0) {
                return e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return e.this.read(sink, offset, byteCount);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i = iRemaining;
        while (i > 0) {
            l0 l0VarJ0 = J0(1);
            int iMin = Math.min(i, 8192 - l0VarJ0.limit);
            source.get(l0VarJ0.data, l0VarJ0.limit, iMin);
            i -= iMin;
            l0VarJ0.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    public int read(@NotNull byte[] sink, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        okio.b.b(sink.length, offset, byteCount);
        l0 l0Var = this.head;
        if (l0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, l0Var.limit - l0Var.pos);
        byte[] bArr = l0Var.data;
        int i = l0Var.pos;
        ArraysKt.copyInto(bArr, sink, offset, i, i + iMin);
        l0Var.pos += iMin;
        v0(getSize() - ((long) iMin));
        if (l0Var.pos == l0Var.limit) {
            this.head = l0Var.b();
            m0.b(l0Var);
        }
        return iMin;
    }

    @Override // okio.o0
    public void write(@NotNull e source, long byteCount) {
        l0 l0Var;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            okio.b.b(source.getSize(), 0L, byteCount);
            while (byteCount > 0) {
                l0 l0Var2 = source.head;
                Intrinsics.checkNotNull(l0Var2);
                int i = l0Var2.limit;
                l0 l0Var3 = source.head;
                Intrinsics.checkNotNull(l0Var3);
                if (byteCount < i - l0Var3.pos) {
                    l0 l0Var4 = this.head;
                    if (l0Var4 != null) {
                        Intrinsics.checkNotNull(l0Var4);
                        l0Var = l0Var4.prev;
                    } else {
                        l0Var = null;
                    }
                    if (l0Var != null && l0Var.owner) {
                        if ((((long) l0Var.limit) + byteCount) - ((long) (l0Var.shared ? 0 : l0Var.pos)) <= 8192) {
                            l0 l0Var5 = source.head;
                            Intrinsics.checkNotNull(l0Var5);
                            l0Var5.g(l0Var, (int) byteCount);
                            source.v0(source.getSize() - byteCount);
                            v0(getSize() + byteCount);
                            return;
                        }
                    }
                    l0 l0Var6 = source.head;
                    Intrinsics.checkNotNull(l0Var6);
                    source.head = l0Var6.e((int) byteCount);
                }
                l0 l0Var7 = source.head;
                Intrinsics.checkNotNull(l0Var7);
                long j = l0Var7.limit - l0Var7.pos;
                source.head = l0Var7.b();
                l0 l0Var8 = this.head;
                if (l0Var8 == null) {
                    this.head = l0Var7;
                    l0Var7.prev = l0Var7;
                    l0Var7.next = l0Var7;
                } else {
                    Intrinsics.checkNotNull(l0Var8);
                    l0 l0Var9 = l0Var8.prev;
                    Intrinsics.checkNotNull(l0Var9);
                    l0Var9.c(l0Var7).a();
                }
                source.v0(source.getSize() - j);
                v0(getSize() + j);
                byteCount -= j;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // okio.q0
    public long read(@NotNull e sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (byteCount > getSize()) {
            byteCount = getSize();
        }
        sink.write(this, byteCount);
        return byteCount;
    }
}

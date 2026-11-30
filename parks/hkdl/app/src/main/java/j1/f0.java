package j1;

import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\bâ\u0001\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010Y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bZ\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\be\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010l\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bk\u0010\bR\u0017\u0010n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bo\u0010\u0006\u001a\u0004\bp\u0010\bR\u0017\u0010s\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\br\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010u\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bt\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\bw\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010\u007f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b}\u0010\u0006\u001a\u0004\b~\u0010\bR\u001a\u0010\u0082\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\u0006\u001a\u0005\b\u0081\u0001\u0010\bR\u001a\u0010\u0085\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0006\u001a\u0005\b\u0084\u0001\u0010\bR\u0019\u0010\u0087\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0086\u0001\u0010\u0006\u001a\u0004\bK\u0010\bR\u0019\u0010\u0089\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0088\u0001\u0010\u0006\u001a\u0004\bN\u0010\bR\u0019\u0010\u008b\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u008a\u0001\u0010\u0006\u001a\u0004\bQ\u0010\bR\u0019\u0010\u008d\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0004\bS\u0010\bR\u0019\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u008e\u0001\u0010\u0006\u001a\u0004\bU\u0010\bR\u001a\u0010\u0092\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0005\b\u0091\u0001\u0010\bR\u001a\u0010\u0095\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u0006\u001a\u0005\b\u0094\u0001\u0010\bR\u001a\u0010\u0098\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u0006\u001a\u0005\b\u0097\u0001\u0010\bR\u0019\u0010\u009a\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0099\u0001\u0010\u0006\u001a\u0004\bW\u0010\bR\u0019\u0010\u009c\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009b\u0001\u0010\u0006\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\u009f\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\u0006\u001a\u0005\b\u009e\u0001\u0010\bR\u001a\u0010¢\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b \u0001\u0010\u0006\u001a\u0005\b¡\u0001\u0010\bR\u001a\u0010¥\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010\u0006\u001a\u0005\b¤\u0001\u0010\bR\u0019\u0010§\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b¦\u0001\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0019\u0010©\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b¨\u0001\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0019\u0010«\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bª\u0001\u0010\u0006\u001a\u0004\b^\u0010\bR\u0019\u0010\u00ad\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b¬\u0001\u0010\u0006\u001a\u0004\ba\u0010\bR\u0019\u0010¯\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b®\u0001\u0010\u0006\u001a\u0004\bd\u0010\bR\u001a\u0010²\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b°\u0001\u0010\u0006\u001a\u0005\b±\u0001\u0010\bR\u001a\u0010µ\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b³\u0001\u0010\u0006\u001a\u0005\b´\u0001\u0010\bR\u001a\u0010¸\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¶\u0001\u0010\u0006\u001a\u0005\b·\u0001\u0010\bR\u0019\u0010º\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b¹\u0001\u0010\u0006\u001a\u0004\bg\u0010\bR\u0019\u0010¼\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b»\u0001\u0010\u0006\u001a\u0004\bj\u0010\bR\u001a\u0010¿\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b½\u0001\u0010\u0006\u001a\u0005\b¾\u0001\u0010\bR\u001a\u0010Â\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bÀ\u0001\u0010\u0006\u001a\u0005\bÁ\u0001\u0010\bR\u001a\u0010Å\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bÃ\u0001\u0010\u0006\u001a\u0005\bÄ\u0001\u0010\bR\u0019\u0010Ç\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÆ\u0001\u0010\u0006\u001a\u0004\bm\u0010\bR\u0019\u0010É\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÈ\u0001\u0010\u0006\u001a\u0004\bo\u0010\bR\u0019\u0010Ë\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÊ\u0001\u0010\u0006\u001a\u0004\br\u0010\bR\u0019\u0010Í\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÌ\u0001\u0010\u0006\u001a\u0004\bt\u0010\bR\u0019\u0010Ï\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÎ\u0001\u0010\u0006\u001a\u0004\bv\u0010\bR\u001a\u0010Ò\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bÐ\u0001\u0010\u0006\u001a\u0005\bÑ\u0001\u0010\bR\u001a\u0010Õ\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bÓ\u0001\u0010\u0006\u001a\u0005\bÔ\u0001\u0010\bR\u001a\u0010Ø\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bÖ\u0001\u0010\u0006\u001a\u0005\b×\u0001\u0010\bR\u0019\u0010Ú\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÙ\u0001\u0010\u0006\u001a\u0004\by\u0010\bR\u0019\u0010Ü\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\bÛ\u0001\u0010\u0006\u001a\u0004\b{\u0010\bR\u001a\u0010ß\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bÝ\u0001\u0010\u0006\u001a\u0005\bÞ\u0001\u0010\bR\u001a\u0010â\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bà\u0001\u0010\u0006\u001a\u0005\bá\u0001\u0010\bR\u001a\u0010å\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bã\u0001\u0010\u0006\u001a\u0005\bä\u0001\u0010\b¨\u0006æ\u0001"}, d2 = {"Lj1/f0;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "b", "J", "getBlack-0d7_KjU", "()J", "Black", "c", "getError0-0d7_KjU", "Error0", "d", "a", "Error10", "e", "Error100", "f", "Error20", "g", "Error30", "h", "Error40", "i", "getError50-0d7_KjU", "Error50", "j", "getError60-0d7_KjU", "Error60", "k", "getError70-0d7_KjU", "Error70", "l", "Error80", "m", "Error90", "n", "getError95-0d7_KjU", "Error95", "o", "getError99-0d7_KjU", "Error99", "p", "Neutral0", "q", "Neutral10", "r", "Neutral100", "s", "Neutral12", "t", "Neutral17", "u", "Neutral20", "v", "Neutral22", "w", "Neutral24", "x", "getNeutral30-0d7_KjU", "Neutral30", "y", "Neutral4", "z", "getNeutral40-0d7_KjU", "Neutral40", "A", "getNeutral50-0d7_KjU", "Neutral50", "B", "Neutral6", "C", "getNeutral60-0d7_KjU", "Neutral60", "D", "getNeutral70-0d7_KjU", "Neutral70", "E", "getNeutral80-0d7_KjU", "Neutral80", "F", "Neutral87", "G", "Neutral90", "H", "Neutral92", "I", "Neutral94", "Neutral95", "K", "Neutral96", "L", "Neutral98", "M", "getNeutral99-0d7_KjU", "Neutral99", "N", "getNeutralVariant0-0d7_KjU", "NeutralVariant0", "O", "getNeutralVariant10-0d7_KjU", "NeutralVariant10", "P", "getNeutralVariant100-0d7_KjU", "NeutralVariant100", "Q", "getNeutralVariant20-0d7_KjU", "NeutralVariant20", "R", "NeutralVariant30", "S", "getNeutralVariant40-0d7_KjU", "NeutralVariant40", "T", "NeutralVariant50", "U", "NeutralVariant60", "V", "getNeutralVariant70-0d7_KjU", "NeutralVariant70", "W", "NeutralVariant80", "X", "NeutralVariant90", "Y", "getNeutralVariant95-0d7_KjU", "NeutralVariant95", "Z", "getNeutralVariant99-0d7_KjU", "NeutralVariant99", "a0", "getPrimary0-0d7_KjU", "Primary0", "b0", "Primary10", "c0", "Primary100", "d0", "Primary20", "e0", "Primary30", "f0", "Primary40", "g0", "getPrimary50-0d7_KjU", "Primary50", "h0", "getPrimary60-0d7_KjU", "Primary60", "i0", "getPrimary70-0d7_KjU", "Primary70", "j0", "Primary80", "k0", "Primary90", "l0", "getPrimary95-0d7_KjU", "Primary95", "m0", "getPrimary99-0d7_KjU", "Primary99", "n0", "getSecondary0-0d7_KjU", "Secondary0", "o0", "Secondary10", "p0", "Secondary100", "q0", "Secondary20", "r0", "Secondary30", "s0", "Secondary40", "t0", "getSecondary50-0d7_KjU", "Secondary50", "u0", "getSecondary60-0d7_KjU", "Secondary60", "v0", "getSecondary70-0d7_KjU", "Secondary70", "w0", "Secondary80", "x0", "Secondary90", "y0", "getSecondary95-0d7_KjU", "Secondary95", "z0", "getSecondary99-0d7_KjU", "Secondary99", "A0", "getTertiary0-0d7_KjU", "Tertiary0", "B0", "Tertiary10", "C0", "Tertiary100", "D0", "Tertiary20", "E0", "Tertiary30", "F0", "Tertiary40", "G0", "getTertiary50-0d7_KjU", "Tertiary50", "H0", "getTertiary60-0d7_KjU", "Tertiary60", "I0", "getTertiary70-0d7_KjU", "Tertiary70", "J0", "Tertiary80", "K0", "Tertiary90", "L0", "getTertiary95-0d7_KjU", "Tertiary95", "M0", "getTertiary99-0d7_KjU", "Tertiary99", "N0", "getWhite-0d7_KjU", "White", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f17696a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long Black = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final long Error0 = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final long Error10 = androidx.compose.ui.graphics.k0.f(65, 14, 11, 0, 8, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final long Error100 = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final long Error20 = androidx.compose.ui.graphics.k0.f(96, 20, 16, 0, 8, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final long Error30 = androidx.compose.ui.graphics.k0.f(140, 29, 24, 0, 8, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final long Error40 = androidx.compose.ui.graphics.k0.f(179, 38, 30, 0, 8, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final long Error50 = androidx.compose.ui.graphics.k0.f(220, 54, 46, 0, 8, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final long Error60 = androidx.compose.ui.graphics.k0.f(228, 105, 98, 0, 8, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final long Error70 = androidx.compose.ui.graphics.k0.f(236, 146, 142, 0, 8, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final long Error80 = androidx.compose.ui.graphics.k0.f(242, 184, 181, 0, 8, null);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final long Error90 = androidx.compose.ui.graphics.k0.f(249, 222, 220, 0, 8, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final long Error95 = androidx.compose.ui.graphics.k0.f(252, 238, 238, 0, 8, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final long Error99 = androidx.compose.ui.graphics.k0.f(255, 251, 249, 0, 8, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral0 = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral10 = androidx.compose.ui.graphics.k0.f(29, 27, 32, 0, 8, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral100 = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral12 = androidx.compose.ui.graphics.k0.f(33, 31, 38, 0, 8, null);

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral17 = androidx.compose.ui.graphics.k0.f(43, 41, 48, 0, 8, null);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral20 = androidx.compose.ui.graphics.k0.f(50, 47, 53, 0, 8, null);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral22 = androidx.compose.ui.graphics.k0.f(54, 52, 59, 0, 8, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral24 = androidx.compose.ui.graphics.k0.f(59, 56, 62, 0, 8, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral30 = androidx.compose.ui.graphics.k0.f(72, 70, 76, 0, 8, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral4 = androidx.compose.ui.graphics.k0.f(15, 13, 19, 0, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final long Neutral40 = androidx.compose.ui.graphics.k0.f(96, 93, 100, 0, 8, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final long Neutral50 = androidx.compose.ui.graphics.k0.f(121, 118, 125, 0, 8, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final long Neutral6 = androidx.compose.ui.graphics.k0.f(20, 18, 24, 0, 8, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final long Neutral60 = androidx.compose.ui.graphics.k0.f(147, 143, 150, 0, 8, null);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final long Neutral70 = androidx.compose.ui.graphics.k0.f(174, 169, 177, 0, 8, null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final long Neutral80 = androidx.compose.ui.graphics.k0.f(202, 197, 205, 0, 8, null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final long Neutral87 = androidx.compose.ui.graphics.k0.f(222, 216, 225, 0, 8, null);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final long Neutral90 = androidx.compose.ui.graphics.k0.f(230, 224, 233, 0, 8, null);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final long Neutral92 = androidx.compose.ui.graphics.k0.f(236, 230, 240, 0, 8, null);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final long Neutral94 = androidx.compose.ui.graphics.k0.f(243, 237, 247, 0, 8, null);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final long Neutral95 = androidx.compose.ui.graphics.k0.f(245, 239, 247, 0, 8, null);

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final long Neutral96 = androidx.compose.ui.graphics.k0.f(247, 242, 250, 0, 8, null);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final long Neutral98 = androidx.compose.ui.graphics.k0.f(254, 247, 255, 0, 8, null);

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final long Neutral99 = androidx.compose.ui.graphics.k0.f(255, 251, 255, 0, 8, null);

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final long NeutralVariant0 = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final long NeutralVariant10 = androidx.compose.ui.graphics.k0.f(29, 26, 34, 0, 8, null);

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final long NeutralVariant100 = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final long NeutralVariant20 = androidx.compose.ui.graphics.k0.f(50, 47, 55, 0, 8, null);

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final long NeutralVariant30 = androidx.compose.ui.graphics.k0.f(73, 69, 79, 0, 8, null);

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final long NeutralVariant40 = androidx.compose.ui.graphics.k0.f(96, 93, LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_NO_DATA, 0, 8, null);

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final long NeutralVariant50 = androidx.compose.ui.graphics.k0.f(121, 116, 126, 0, 8, null);

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final long NeutralVariant60 = androidx.compose.ui.graphics.k0.f(147, 143, 153, 0, 8, null);

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final long NeutralVariant70 = androidx.compose.ui.graphics.k0.f(174, 169, 180, 0, 8, null);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final long NeutralVariant80 = androidx.compose.ui.graphics.k0.f(202, 196, 208, 0, 8, null);

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final long NeutralVariant90 = androidx.compose.ui.graphics.k0.f(231, 224, 236, 0, 8, null);

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final long NeutralVariant95 = androidx.compose.ui.graphics.k0.f(245, 238, 250, 0, 8, null);

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final long NeutralVariant99 = androidx.compose.ui.graphics.k0.f(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary0 = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary10 = androidx.compose.ui.graphics.k0.f(33, 0, 93, 0, 8, null);

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary100 = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary20 = androidx.compose.ui.graphics.k0.f(56, 30, 114, 0, 8, null);

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary30 = androidx.compose.ui.graphics.k0.f(79, 55, 139, 0, 8, null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary40 = androidx.compose.ui.graphics.k0.f(103, 80, 164, 0, 8, null);

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary50 = androidx.compose.ui.graphics.k0.f(127, 103, 190, 0, 8, null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary60 = androidx.compose.ui.graphics.k0.f(154, 130, 219, 0, 8, null);

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary70 = androidx.compose.ui.graphics.k0.f(182, 157, 248, 0, 8, null);

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary80 = androidx.compose.ui.graphics.k0.f(208, 188, 255, 0, 8, null);

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary90 = androidx.compose.ui.graphics.k0.f(234, 221, 255, 0, 8, null);

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary95 = androidx.compose.ui.graphics.k0.f(246, 237, 255, 0, 8, null);

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private static final long Primary99 = androidx.compose.ui.graphics.k0.f(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary0 = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary10 = androidx.compose.ui.graphics.k0.f(29, 25, 43, 0, 8, null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary100 = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary20 = androidx.compose.ui.graphics.k0.f(51, 45, 65, 0, 8, null);

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary30 = androidx.compose.ui.graphics.k0.f(74, 68, 88, 0, 8, null);

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary40 = androidx.compose.ui.graphics.k0.f(98, 91, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED, 0, 8, null);

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary50 = androidx.compose.ui.graphics.k0.f(122, 114, 137, 0, 8, null);

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary60 = androidx.compose.ui.graphics.k0.f(149, 141, 165, 0, 8, null);

    /* JADX INFO: renamed from: v0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary70 = androidx.compose.ui.graphics.k0.f(176, BDLocation.TypeServerError, 192, 0, 8, null);

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary80 = androidx.compose.ui.graphics.k0.f(204, 194, 220, 0, 8, null);

    /* JADX INFO: renamed from: x0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary90 = androidx.compose.ui.graphics.k0.f(232, 222, 248, 0, 8, null);

    /* JADX INFO: renamed from: y0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary95 = androidx.compose.ui.graphics.k0.f(246, 237, 255, 0, 8, null);

    /* JADX INFO: renamed from: z0, reason: collision with root package name and from kotlin metadata */
    private static final long Secondary99 = androidx.compose.ui.graphics.k0.f(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    private static final long Tertiary0 = androidx.compose.ui.graphics.k0.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    private static final long Tertiary10 = androidx.compose.ui.graphics.k0.f(49, 17, 29, 0, 8, null);

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    private static final long Tertiary100 = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    private static final long Tertiary20 = androidx.compose.ui.graphics.k0.f(73, 37, 50, 0, 8, null);

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    private static final long Tertiary30 = androidx.compose.ui.graphics.k0.f(99, 59, 72, 0, 8, null);

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    private static final long Tertiary40 = androidx.compose.ui.graphics.k0.f(125, 82, 96, 0, 8, null);

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    private static final long Tertiary50 = androidx.compose.ui.graphics.k0.f(152, 105, 119, 0, 8, null);

    /* JADX INFO: renamed from: H0, reason: from kotlin metadata */
    private static final long Tertiary60 = androidx.compose.ui.graphics.k0.f(181, 131, 146, 0, 8, null);

    /* JADX INFO: renamed from: I0, reason: from kotlin metadata */
    private static final long Tertiary70 = androidx.compose.ui.graphics.k0.f(210, 157, 172, 0, 8, null);

    /* JADX INFO: renamed from: J0, reason: from kotlin metadata */
    private static final long Tertiary80 = androidx.compose.ui.graphics.k0.f(239, 184, 200, 0, 8, null);

    /* JADX INFO: renamed from: K0, reason: from kotlin metadata */
    private static final long Tertiary90 = androidx.compose.ui.graphics.k0.f(255, 216, 228, 0, 8, null);

    /* JADX INFO: renamed from: L0, reason: from kotlin metadata */
    private static final long Tertiary95 = androidx.compose.ui.graphics.k0.f(255, 236, 241, 0, 8, null);

    /* JADX INFO: renamed from: M0, reason: from kotlin metadata */
    private static final long Tertiary99 = androidx.compose.ui.graphics.k0.f(255, 251, 250, 0, 8, null);

    /* JADX INFO: renamed from: N0, reason: from kotlin metadata */
    private static final long White = androidx.compose.ui.graphics.k0.f(255, 255, 255, 0, 8, null);

    private f0() {
    }

    public final long A() {
        return NeutralVariant60;
    }

    public final long B() {
        return NeutralVariant80;
    }

    public final long C() {
        return NeutralVariant90;
    }

    public final long D() {
        return Primary10;
    }

    public final long E() {
        return Primary100;
    }

    public final long F() {
        return Primary20;
    }

    public final long G() {
        return Primary30;
    }

    public final long H() {
        return Primary40;
    }

    public final long I() {
        return Primary80;
    }

    public final long J() {
        return Primary90;
    }

    public final long K() {
        return Secondary10;
    }

    public final long L() {
        return Secondary100;
    }

    public final long M() {
        return Secondary20;
    }

    public final long N() {
        return Secondary30;
    }

    public final long O() {
        return Secondary40;
    }

    public final long P() {
        return Secondary80;
    }

    public final long Q() {
        return Secondary90;
    }

    public final long R() {
        return Tertiary10;
    }

    public final long S() {
        return Tertiary100;
    }

    public final long T() {
        return Tertiary20;
    }

    public final long U() {
        return Tertiary30;
    }

    public final long V() {
        return Tertiary40;
    }

    public final long W() {
        return Tertiary80;
    }

    public final long X() {
        return Tertiary90;
    }

    public final long a() {
        return Error10;
    }

    public final long b() {
        return Error100;
    }

    public final long c() {
        return Error20;
    }

    public final long d() {
        return Error30;
    }

    public final long e() {
        return Error40;
    }

    public final long f() {
        return Error80;
    }

    public final long g() {
        return Error90;
    }

    public final long h() {
        return Neutral0;
    }

    public final long i() {
        return Neutral10;
    }

    public final long j() {
        return Neutral100;
    }

    public final long k() {
        return Neutral12;
    }

    public final long l() {
        return Neutral17;
    }

    public final long m() {
        return Neutral20;
    }

    public final long n() {
        return Neutral22;
    }

    public final long o() {
        return Neutral24;
    }

    public final long p() {
        return Neutral4;
    }

    public final long q() {
        return Neutral6;
    }

    public final long r() {
        return Neutral87;
    }

    public final long s() {
        return Neutral90;
    }

    public final long t() {
        return Neutral92;
    }

    public final long u() {
        return Neutral94;
    }

    public final long v() {
        return Neutral95;
    }

    public final long w() {
        return Neutral96;
    }

    public final long x() {
        return Neutral98;
    }

    public final long y() {
        return NeutralVariant30;
    }

    public final long z() {
        return NeutralVariant50;
    }
}

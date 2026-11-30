package w40;

import android.text.Spannable;
import android.text.Spanned;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import i50.ItineraryItem;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m60.o;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002J\u0015\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0019R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0011\u001a\u0004\b#\u0010\u0013R\u0019\u0010$\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0013R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010+\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0017\u0010-\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u000eR\u0019\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010:\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b;\u0010\u0013R\u0019\u0010<\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b<\u0010\u0011\u001a\u0004\b=\u0010\u0013R\u0019\u0010>\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\b?\u0010\u0013R\u0019\u0010@\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010\u0011\u001a\u0004\bA\u0010\u0013R\u0019\u0010B\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bB\u0010\u0011\u001a\u0004\bC\u0010\u0013R\u0019\u0010D\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bD\u0010\u0011\u001a\u0004\bE\u0010\u0013R\u0019\u0010F\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010\u0011\u001a\u0004\bG\u0010\u0013R\u0019\u0010H\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bH\u0010\u001f\u001a\u0004\bI\u0010!R$\u0010J\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0011\u001a\u0004\bK\u0010\u0013\"\u0004\bL\u0010\u0019R\u0019\u0010M\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bM\u0010\u0011\u001a\u0004\bN\u0010\u0013R\u0019\u0010O\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bO\u0010\u0011\u001a\u0004\bP\u0010\u0013R\u0019\u0010Q\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bQ\u0010\u0011\u001a\u0004\bR\u0010\u0013R\u0019\u0010S\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bS\u0010\u0011\u001a\u0004\bT\u0010\u0013R\u0017\u0010U\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bU\u0010.\u001a\u0004\bV\u0010\u000eR\u0019\u0010W\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bW\u0010\u0011\u001a\u0004\bX\u0010\u0013R$\u0010Z\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010`\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010\u0011\u001a\u0004\ba\u0010\u0013\"\u0004\bb\u0010\u0019R\u0019\u0010c\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bc\u0010\u001f\u001a\u0004\bd\u0010!R$\u0010e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010\u0011\u001a\u0004\bf\u0010\u0013\"\u0004\bg\u0010\u0019R\u0019\u0010h\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bh\u0010\u0011\u001a\u0004\bi\u0010\u0013R\u0019\u0010j\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bj\u0010\u0011\u001a\u0004\bk\u0010\u0013R\u0019\u0010l\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bl\u0010\u0011\u001a\u0004\bm\u0010\u0013R*\u0010p\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010\u0006\"\u0004\bs\u0010tR*\u0010u\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010q\u001a\u0004\bv\u0010\u0006\"\u0004\bw\u0010tR$\u0010y\u001a\u0004\u0018\u00010x8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R&\u0010\u007f\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010\u0011\u001a\u0005\b\u0080\u0001\u0010\u0013\"\u0005\b\u0081\u0001\u0010\u0019R\u001c\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010\u0011\u001a\u0005\b\u0083\u0001\u0010\u0013R(\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010\u0011\u001a\u0005\b\u0085\u0001\u0010\u0013\"\u0005\b\u0086\u0001\u0010\u0019R,\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010\u0011\u001a\u0005\b\u008f\u0001\u0010\u0013\"\u0005\b\u0090\u0001\u0010\u0019R\u001e\u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010qR(\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010\u0011\u001a\u0005\b\u0093\u0001\u0010\u0013\"\u0005\b\u0094\u0001\u0010\u0019R(\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010\u0011\u001a\u0005\b\u0096\u0001\u0010\u0013\"\u0005\b\u0097\u0001\u0010\u0019R\u001c\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010\u0011\u001a\u0005\b\u0099\u0001\u0010\u0013R\u001c\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0011\u001a\u0005\b\u009b\u0001\u0010\u0013R\u001c\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u0011\u001a\u0005\b\u009d\u0001\u0010\u0013R\u001c\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010\u0011\u001a\u0005\b\u009f\u0001\u0010\u0013R\u001c\u0010 \u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b \u0001\u0010\u0011\u001a\u0005\b¡\u0001\u0010\u0013R\u001c\u0010¢\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u0011\u001a\u0005\b£\u0001\u0010\u0013R\u001c\u0010¤\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\b¤\u0001\u0010\u0011\u001a\u0005\b¥\u0001\u0010\u0013R(\u0010¦\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010\u0011\u001a\u0005\b§\u0001\u0010\u0013\"\u0005\b¨\u0001\u0010\u0019R)\u0010©\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b©\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R)\u0010®\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010ª\u0001\u001a\u0006\b®\u0001\u0010«\u0001\"\u0006\b¯\u0001\u0010\u00ad\u0001R)\u0010°\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010ª\u0001\u001a\u0006\b±\u0001\u0010«\u0001\"\u0006\b²\u0001\u0010\u00ad\u0001R(\u0010³\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010\u0011\u001a\u0005\b´\u0001\u0010\u0013\"\u0005\bµ\u0001\u0010\u0019R'\u0010¶\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b¶\u0001\u0010.\u001a\u0005\b·\u0001\u0010\u000e\"\u0006\b¸\u0001\u0010¹\u0001R(\u0010º\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bº\u0001\u0010\u0011\u001a\u0005\b»\u0001\u0010\u0013\"\u0005\b¼\u0001\u0010\u0019R'\u0010½\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b½\u0001\u0010.\u001a\u0005\b¾\u0001\u0010\u000e\"\u0006\b¿\u0001\u0010¹\u0001R\u001c\u0010À\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\bÀ\u0001\u0010\u0011\u001a\u0005\bÁ\u0001\u0010\u0013R\u001c\u0010Â\u0001\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\bÂ\u0001\u0010\u0011\u001a\u0005\bÃ\u0001\u0010\u0013R!\u0010Å\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ä\u0001\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÅ\u0001\u0010qR8\u0010Ç\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010Æ\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R)\u0010Í\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0001\u0010ª\u0001\u001a\u0006\bÎ\u0001\u0010«\u0001\"\u0006\bÏ\u0001\u0010\u00ad\u0001R)\u0010Ð\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010ª\u0001\u001a\u0006\bÑ\u0001\u0010«\u0001\"\u0006\bÒ\u0001\u0010\u00ad\u0001R)\u0010Ó\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010ª\u0001\u001a\u0006\bÔ\u0001\u0010«\u0001\"\u0006\bÕ\u0001\u0010\u00ad\u0001R'\u0010Ö\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÖ\u0001\u0010.\u001a\u0005\b×\u0001\u0010\u000e\"\u0006\bØ\u0001\u0010¹\u0001R)\u0010Ù\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010ª\u0001\u001a\u0006\bÚ\u0001\u0010«\u0001\"\u0006\bÛ\u0001\u0010\u00ad\u0001R(\u0010Ü\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÜ\u0001\u0010\u0011\u001a\u0005\bÝ\u0001\u0010\u0013\"\u0005\bÞ\u0001\u0010\u0019R)\u0010ß\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010ª\u0001\u001a\u0006\bß\u0001\u0010«\u0001\"\u0006\bà\u0001\u0010\u00ad\u0001R+\u0010á\u0001\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R+\u0010ç\u0001\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bç\u0001\u0010â\u0001\u001a\u0006\bè\u0001\u0010ä\u0001\"\u0006\bé\u0001\u0010æ\u0001R+\u0010ê\u0001\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bê\u0001\u0010â\u0001\u001a\u0006\bë\u0001\u0010ä\u0001\"\u0006\bì\u0001\u0010æ\u0001R+\u0010í\u0001\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010â\u0001\u001a\u0006\bî\u0001\u0010ä\u0001\"\u0006\bï\u0001\u0010æ\u0001R'\u0010ð\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bð\u0001\u0010.\u001a\u0005\bñ\u0001\u0010\u000e\"\u0006\bò\u0001\u0010¹\u0001R\u001f\u0010ô\u0001\u001a\u0005\u0018\u00010ó\u00018\u0006¢\u0006\u0010\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001R3\u0010û\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030ù\u0001\u0018\u00010ø\u0001j\u0005\u0018\u0001`ú\u00018\u0006¢\u0006\u0010\n\u0006\bû\u0001\u0010È\u0001\u001a\u0006\bü\u0001\u0010Ê\u0001R\u001f\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u00018\u0006¢\u0006\u0010\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001f\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0006¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0013\u0010\u0088\u0002\u001a\u00020\u000f8F¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010\u0013¨\u0006\u0089\u0002"}, d2 = {"Lw40/m;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Ljava/io/Serializable;", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "d", "()Ljava/util/List;", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "getViewType", "()I", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "c", "avatarURL", "getAvatarURL", "setAvatarURL", "(Ljava/lang/String;)V", APIConstants.JsonKeys.NAME, "getName", "setName", "Landroid/text/Spannable;", "itemName", "Landroid/text/Spannable;", "getItemName", "()Landroid/text/Spannable;", APIConstants.UrlParams.PARK, "getPark", "land", "getLand", "Ljava/util/Date;", "startDate", "Ljava/util/Date;", "i", "()Ljava/util/Date;", "endDate", "getEndDate", AnonymousPartySizeAdapter.PARTY_SIZE, "I", "getPartySize", "Li50/p;", "itineraryItem", "Li50/p;", "getItineraryItem", "()Li50/p;", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "viewingArea", "getViewingArea", "cuisine", "getCuisine", "startTimeHeader", "getStartTimeHeader", "startTime", "getStartTime", "endTimeHeader", "getEndTimeHeader", "endTime", "getEndTime", "recommendedArrivalHeader", "getRecommendedArrivalHeader", "helperHeader", "getHelperHeader", "recommendedArrivalTime", "getRecommendedArrivalTime", "setRecommendedArrivalTime", "forecastedWaitTimeHeader", "getForecastedWaitTimeHeader", "forecastedWaitTime", "getForecastedWaitTime", "showtimeReservationTimeHeader", "getShowtimeReservationTimeHeader", "showtimeReservationTime", "getShowtimeReservationTime", "progressBarProgress", "getProgressBarProgress", "pricePerGuest", "getPricePerGuest", "Landroid/text/Spanned;", "statusTextIcon", "Landroid/text/Spanned;", "getStatusTextIcon", "()Landroid/text/Spanned;", "setStatusTextIcon", "(Landroid/text/Spanned;)V", "statusDescription", "getStatusDescription", "setStatusDescription", "itemDescription", "getItemDescription", "primaryCTALabel", "getPrimaryCTALabel", "setPrimaryCTALabel", "secondaryCTALabel", "getSecondaryCTALabel", "activityType", "getActivityType", "activityTypeIcon", "getActivityTypeIcon", "", "", "statuses", "Ljava/util/List;", "getStatuses", "setStatuses", "(Ljava/util/List;)V", "footers", "getFooters", "setFooters", "Lw40/a;", "bottomDescription", "Lw40/a;", "getBottomDescription", "()Lw40/a;", "setBottomDescription", "(Lw40/a;)V", "loadingMessage", "getLoadingMessage", "setLoadingMessage", "itemType", "e", "recommendedActivityType", "g", "setRecommendedActivityType", "Ly50/e;", "recommenderRAActivityContent", "Ly50/e;", "h", "()Ly50/e;", "setRecommenderRAActivityContent", "(Ly50/e;)V", "recommendedActivityParkId", "getRecommendedActivityParkId", "setRecommendedActivityParkId", "_guestList", "cardAccessibilityLabel", "getCardAccessibilityLabel", "setCardAccessibilityLabel", "cardAccessibilityHint", "getCardAccessibilityHint", "setCardAccessibilityHint", "activityTypeAccessibilityLabel", "getActivityTypeAccessibilityLabel", "planDetailsAccessibilityLabel", "getPlanDetailsAccessibilityLabel", "guestAvatarAccessibilityLabel", "getGuestAvatarAccessibilityLabel", "guestAvatarAccessibilityHint", "getGuestAvatarAccessibilityHint", "disclaimerPolicyAccessibilityLabel", "getDisclaimerPolicyAccessibilityLabel", "ellipsesMenuButtonAccessibilityLabel", "getEllipsesMenuButtonAccessibilityLabel", "statusImageURL", "getStatusImageURL", "analyticsTag", "getAnalyticsTag", "setAnalyticsTag", "isExistingPlanItem", "Z", "()Z", "setExistingPlanItem", "(Z)V", "isRecommendedActivityItem", "setRecommendedActivityItem", "showRecommendationBackground", "getShowRecommendationBackground", "setShowRecommendationBackground", "virtualQueueProgressContentId", "getVirtualQueueProgressContentId", "setVirtualQueueProgressContentId", "virtualQueueProgressState", "getVirtualQueueProgressState", "setVirtualQueueProgressState", "(I)V", "detailsDeepLinkURL", "getDetailsDeepLinkURL", "setDetailsDeepLinkURL", "priorityLevel", "getPriorityLevel", "setPriorityLevel", "dashboardImageType", "getDashboardImageType", "dashboardImageUrl", "getDashboardImageUrl", "Lm60/o;", "_submenuTypes", "", "analyticsContext", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "setAnalyticsContext", "(Ljava/util/Map;)V", "hideImage", "getHideImage", "setHideImage", "heightConsiderationsSelected", "getHeightConsiderationsSelected", "setHeightConsiderationsSelected", "showAccessibilitySelected", "getShowAccessibilitySelected", "setShowAccessibilitySelected", "_metaTier", "get_metaTier", "set_metaTier", "hasWhyThis", "getHasWhyThis", "setHasWhyThis", "whyThisDescription", "getWhyThisDescription", "setWhyThisDescription", "isMustDo", "setMustDo", "hideParkPass", "Ljava/lang/Boolean;", "getHideParkPass", "()Ljava/lang/Boolean;", "setHideParkPass", "(Ljava/lang/Boolean;)V", "hideLocationHeader", "getHideLocationHeader", "setHideLocationHeader", "hideParkName", "getHideParkName", "setHideParkName", "disableItemClick", "getDisableItemClick", "setDisableItemClick", "_viewType", "get_viewType", "set_viewType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "thumbnail", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getThumbnail", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "", "Lc40/c;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "imageData", "getImageData", "Ly50/a;", "bundleBannerContent", "Ly50/a;", "b", "()Ly50/a;", "Ly50/d;", "premierBannerUIContent", "Ly50/d;", "f", "()Ly50/d;", "j", "trimmedName", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class m implements MADiffUtilAdapterItem, Serializable {
    private final List<Guest> _guestList;
    private int _metaTier;
    private List<? extends o> _submenuTypes;
    private int _viewType;
    private final String activityType;
    private final String activityTypeAccessibilityLabel;
    private final String activityTypeIcon;
    private Map<String, String> analyticsContext;
    private String analyticsTag;
    private String avatarURL;
    private a bottomDescription;
    private final y50.a bundleBannerContent;
    private String cardAccessibilityHint;
    private String cardAccessibilityLabel;
    private final String cuisine;
    private final String dashboardImageType;
    private final String dashboardImageUrl;
    private String detailsDeepLinkURL;
    private Boolean disableItemClick;
    private final String disclaimerPolicyAccessibilityLabel;
    private final String ellipsesMenuButtonAccessibilityLabel;
    private final Date endDate;
    private final String endTime;
    private final String endTimeHeader;
    private final Facility facility;
    private final String facilityId;
    private List<Object> footers;
    private final String forecastedWaitTime;
    private final String forecastedWaitTimeHeader;
    private final String guestAvatarAccessibilityHint;
    private final String guestAvatarAccessibilityLabel;
    private boolean hasWhyThis;
    private boolean heightConsiderationsSelected;
    private final Spannable helperHeader;
    private boolean hideImage;
    private Boolean hideLocationHeader;
    private Boolean hideParkName;
    private Boolean hideParkPass;
    private final String id;
    private final Map<String, c40.c> imageData;
    private boolean isExistingPlanItem;
    private boolean isMustDo;
    private boolean isRecommendedActivityItem;
    private final Spannable itemDescription;
    private final Spannable itemName;
    private final String itemType;
    private final transient ItineraryItem itineraryItem;
    private final String land;
    private String loadingMessage;
    private String name;
    private final String park;
    private final int partySize;
    private final String planDetailsAccessibilityLabel;
    private final y50.d premierBannerUIContent;
    private final String pricePerGuest;
    private String primaryCTALabel;
    private int priorityLevel;
    private final int progressBarProgress;
    private String recommendedActivityParkId;
    private String recommendedActivityType;
    private final String recommendedArrivalHeader;
    private String recommendedArrivalTime;
    private y50.e recommenderRAActivityContent;
    private final String secondaryCTALabel;
    private boolean showAccessibilitySelected;
    private boolean showRecommendationBackground;
    private final String showtimeReservationTime;
    private final String showtimeReservationTimeHeader;
    private final Date startDate;
    private final String startTime;
    private final String startTimeHeader;
    private String statusDescription;
    private final String statusImageURL;
    private Spanned statusTextIcon;
    private List<Object> statuses;
    private final MAAssetType thumbnail;
    private final String viewingArea;
    private String virtualQueueProgressContentId;
    private int virtualQueueProgressState;
    private String whyThisDescription;

    public Map<String, String> a() {
        return this.analyticsContext;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final y50.a getBundleBannerContent() {
        return this.bundleBannerContent;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    public boolean compareContentTo(MADiffUtilAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof m)) {
            return false;
        }
        m mVar = (m) other;
        return Intrinsics.areEqual(this.facilityId, mVar.facilityId) && Intrinsics.areEqual(this.avatarURL, mVar.avatarURL) && Intrinsics.areEqual(this.name, mVar.name) && Intrinsics.areEqual(this.itemName, mVar.itemName) && Intrinsics.areEqual(this.park, mVar.park) && Intrinsics.areEqual(this.land, mVar.land) && Intrinsics.areEqual(this.startDate, mVar.startDate) && Intrinsics.areEqual(this.endDate, mVar.endDate) && this.partySize == mVar.partySize && Intrinsics.areEqual(this.itineraryItem, mVar.itineraryItem) && Intrinsics.areEqual(this.facility, mVar.facility) && Intrinsics.areEqual(this.viewingArea, mVar.viewingArea) && Intrinsics.areEqual(this.cuisine, mVar.cuisine) && Intrinsics.areEqual(this.startTimeHeader, mVar.startTimeHeader) && Intrinsics.areEqual(this.startTime, mVar.startTime) && Intrinsics.areEqual(this.endTimeHeader, mVar.endTimeHeader) && Intrinsics.areEqual(this.endTime, mVar.endTime) && Intrinsics.areEqual(this.recommendedArrivalHeader, mVar.recommendedArrivalHeader) && Intrinsics.areEqual(this.helperHeader, mVar.helperHeader) && Intrinsics.areEqual(this.recommendedArrivalTime, mVar.recommendedArrivalTime) && Intrinsics.areEqual(this.forecastedWaitTimeHeader, mVar.forecastedWaitTimeHeader) && Intrinsics.areEqual(this.forecastedWaitTime, mVar.forecastedWaitTime) && Intrinsics.areEqual(this.showtimeReservationTimeHeader, mVar.showtimeReservationTimeHeader) && Intrinsics.areEqual(this.showtimeReservationTime, mVar.showtimeReservationTime) && this.progressBarProgress == mVar.progressBarProgress && Intrinsics.areEqual(this.pricePerGuest, mVar.pricePerGuest) && Intrinsics.areEqual(this.statusTextIcon, mVar.statusTextIcon) && Intrinsics.areEqual(this.statusDescription, mVar.statusDescription) && Intrinsics.areEqual(this.itemDescription, mVar.itemDescription) && Intrinsics.areEqual(this.primaryCTALabel, mVar.primaryCTALabel) && Intrinsics.areEqual(this.secondaryCTALabel, mVar.secondaryCTALabel) && Intrinsics.areEqual(this.activityType, mVar.activityType) && Intrinsics.areEqual(this.activityTypeIcon, mVar.activityTypeIcon) && Intrinsics.areEqual(this.bottomDescription, mVar.bottomDescription) && Intrinsics.areEqual(this.loadingMessage, mVar.loadingMessage) && Intrinsics.areEqual(this.itemType, mVar.itemType) && Intrinsics.areEqual(this.recommendedActivityType, mVar.recommendedActivityType) && Intrinsics.areEqual(this.recommenderRAActivityContent, mVar.recommenderRAActivityContent) && Intrinsics.areEqual(this.recommendedActivityParkId, mVar.recommendedActivityParkId) && Intrinsics.areEqual(this._guestList, mVar._guestList) && Intrinsics.areEqual(this.cardAccessibilityLabel, mVar.cardAccessibilityLabel) && Intrinsics.areEqual(this.cardAccessibilityHint, mVar.cardAccessibilityHint) && Intrinsics.areEqual(this.activityTypeAccessibilityLabel, mVar.activityTypeAccessibilityLabel) && Intrinsics.areEqual(this.planDetailsAccessibilityLabel, mVar.planDetailsAccessibilityLabel) && Intrinsics.areEqual(this.guestAvatarAccessibilityLabel, mVar.guestAvatarAccessibilityLabel) && Intrinsics.areEqual(this.guestAvatarAccessibilityHint, mVar.guestAvatarAccessibilityHint) && Intrinsics.areEqual(this.statuses, mVar.statuses) && Intrinsics.areEqual(this.footers, mVar.footers) && Intrinsics.areEqual(this.disclaimerPolicyAccessibilityLabel, mVar.disclaimerPolicyAccessibilityLabel) && Intrinsics.areEqual(this.ellipsesMenuButtonAccessibilityLabel, mVar.ellipsesMenuButtonAccessibilityLabel) && Intrinsics.areEqual(this.statusImageURL, mVar.statusImageURL) && Intrinsics.areEqual(this.analyticsTag, mVar.analyticsTag) && this.isExistingPlanItem == mVar.isExistingPlanItem && this.isRecommendedActivityItem == mVar.isRecommendedActivityItem && this.showRecommendationBackground == mVar.showRecommendationBackground && Intrinsics.areEqual(this.virtualQueueProgressContentId, mVar.virtualQueueProgressContentId) && this.virtualQueueProgressState == mVar.virtualQueueProgressState && Intrinsics.areEqual(this.detailsDeepLinkURL, mVar.detailsDeepLinkURL) && this.priorityLevel == mVar.priorityLevel && Intrinsics.areEqual(this.dashboardImageType, mVar.dashboardImageType) && Intrinsics.areEqual(this.dashboardImageUrl, mVar.dashboardImageUrl) && Intrinsics.areEqual(this._submenuTypes, mVar._submenuTypes) && Intrinsics.areEqual(a(), mVar.a()) && this.hideImage == mVar.hideImage && this.heightConsiderationsSelected == mVar.heightConsiderationsSelected && this.showAccessibilitySelected == mVar.showAccessibilitySelected && this._metaTier == mVar._metaTier && this.hasWhyThis == mVar.hasWhyThis && Intrinsics.areEqual(this.whyThisDescription, mVar.whyThisDescription) && this.isMustDo == mVar.isMustDo && Intrinsics.areEqual(this.hideParkPass, mVar.hideParkPass) && Intrinsics.areEqual(this.hideLocationHeader, mVar.hideLocationHeader) && Intrinsics.areEqual(this.hideParkName, mVar.hideParkName) && Intrinsics.areEqual(this.disableItemClick, mVar.disableItemClick) && this._viewType == mVar._viewType && Intrinsics.areEqual(this.thumbnail, mVar.thumbnail) && Intrinsics.areEqual(this.imageData, mVar.imageData) && Intrinsics.areEqual(this.bundleBannerContent, mVar.bundleBannerContent) && Intrinsics.areEqual(this.premierBannerUIContent, mVar.premierBannerUIContent);
    }

    public final List<Guest> d() {
        return this._guestList;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final y50.d getPremierBannerUIContent() {
        return this.premierBannerUIContent;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: getViewType, reason: from getter */
    public int get_viewType() {
        return this._viewType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final y50.e getRecommenderRAActivityContent() {
        return this.recommenderRAActivityContent;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    public boolean isTheSameAs(MADiffUtilAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof m) && Intrinsics.areEqual(this.id, ((m) other).id);
    }

    public final String j() {
        String str = Pattern.compile("–", 16).split(this.name)[0];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }
}

package iu;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import au.CategoryFacilities;
import bu.PinStackDialogData;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterSelections;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Named;
import jt.FacilityTypeUIModel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 ó\u00012\u00020\u0001:\u0004ô\u0001õ\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u0019J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\u0019J\u000f\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010\u0019J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010'J\u0017\u0010,\u001a\u00020\u00172\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\u001cJ\u001d\u00102\u001a\u00020\u00172\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b7\u0010\u001cJ\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010\u0019J\r\u00109\u001a\u00020\u0017¢\u0006\u0004\b9\u0010\u0019J\u0015\u0010<\u001a\u00020\u00172\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00172\u0006\u0010;\u001a\u00020>H\u0017¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00172\u0006\u0010;\u001a\u00020AH\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00172\u0006\u0010;\u001a\u00020DH\u0007¢\u0006\u0004\bE\u0010FJ\u001b\u0010H\u001a\u00020\u00172\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0/¢\u0006\u0004\bH\u00103J\u001b\u0010L\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020K\u0018\u00010J0I¢\u0006\u0004\bL\u0010MJ\u0013\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bP\u0010QJ\u0013\u0010S\u001a\b\u0012\u0004\u0012\u00020R0N¢\u0006\u0004\bS\u0010QJ\u000f\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010J¢\u0006\u0004\bX\u0010YJ\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bZ\u0010QJ\u0013\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001a0N¢\u0006\u0004\b[\u0010QJ\u0011\u0010\\\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\b\u0012\u0004\u0012\u0002000NH\u0016¢\u0006\u0004\b^\u0010QJ\u001f\u0010a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020*0_0N¢\u0006\u0004\ba\u0010QJ%\u0010c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/\u0012\u0004\u0012\u00020\u001a0b0N¢\u0006\u0004\bc\u0010QJ5\u0010e\u001a*\u0012&\u0012$\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0N¢\u0006\u0004\be\u0010QJ\u0013\u0010g\u001a\b\u0012\u0004\u0012\u00020f0N¢\u0006\u0004\bg\u0010QJ\u0015\u0010i\u001a\b\u0012\u0004\u0012\u00020h0NH\u0016¢\u0006\u0004\bi\u0010QJ\u001f\u0010k\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020>0b0N¢\u0006\u0004\bk\u0010QJ\u0013\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001a0N¢\u0006\u0004\bl\u0010QJ\u001f\u0010m\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0N¢\u0006\u0004\bm\u0010QJ!\u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0nH\u0016¢\u0006\u0004\bo\u0010pJ\u0015\u0010r\u001a\b\u0012\u0004\u0012\u00020q0NH\u0016¢\u0006\u0004\br\u0010QJ3\u0010s\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0n¢\u0006\u0004\bs\u0010pJ\u0013\u0010u\u001a\b\u0012\u0004\u0012\u00020t0/¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020\u0017¢\u0006\u0004\bw\u0010\u0019J\u0015\u0010y\u001a\u00020\u00172\u0006\u0010x\u001a\u00020\u001a¢\u0006\u0004\by\u0010zJ\u0015\u0010|\u001a\b\u0012\u0004\u0012\u00020{0nH\u0016¢\u0006\u0004\b|\u0010pJ\r\u0010}\u001a\u00020\u0017¢\u0006\u0004\b}\u0010\u0019J\u0016\u0010\u007f\u001a\u00020\u00172\u0006\u0010~\u001a\u00020O¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0082\u0001\u001a\u00020\u00172\u0007\u0010\u0081\u0001\u001a\u00020R¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0084\u0001\u0010\u0019J\u000f\u0010\u0085\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0085\u0001\u0010\u0019J\u0019\u0010\u0087\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u000200¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J$\u0010\u008a\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u0002002\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u001a¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001d\u0010\u008c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/0NH\u0016¢\u0006\u0005\b\u008c\u0001\u0010QJ\u001c\u0010\u008f\u0001\u001a\u00020\u00172\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u0091\u0001\u0010\u001cJ\u000f\u0010\u0092\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0092\u0001\u0010\u0019J\u000f\u0010\u0093\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0093\u0001\u0010\u0019J$\u0010\u0096\u0001\u001a\u00020\u00172\u0007\u0010\u0094\u0001\u001a\u00020*2\u0007\u0010\u0095\u0001\u001a\u00020OH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0017\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0NH\u0016¢\u0006\u0005\b\u0098\u0001\u0010QJ\u000f\u0010\u0099\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u0099\u0001\u0010\u001cJ\u000f\u0010\u009a\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u009a\u0001\u0010\u001cJ\u0011\u0010\u009b\u0001\u001a\u00020\u0017H\u0014¢\u0006\u0005\b\u009b\u0001\u0010\u0019J\u000f\u0010\u009c\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009c\u0001\u0010\u0019J\u0014\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u009f\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010 \u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¡\u0001R\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010¢\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010£\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¤\u0001R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0005\b\u0010\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010¨\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010©\u0001R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010\u0090\u0001R'\u0010®\u0001\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R!\u0010°\u0001\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¢\u0001R!\u0010±\u0001\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¤\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010¤\u0001R!\u0010·\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¢\u0001R!\u0010¸\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¢\u0001R'\u0010¹\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\b¹\u0001\u0010\u001c\"\u0005\b»\u0001\u0010zR\u0018\u0010½\u0001\u001a\u00030¼\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R3\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\r\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u0002000/8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b1\u0010¢\u0001\u001a\u0005\bÃ\u0001\u0010vR \u0010Å\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001d\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001d\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u001d\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020T0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010È\u0001R\u001d\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010È\u0001R\u001d\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020O0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010È\u0001R\u001d\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020R0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010È\u0001R$\u0010Ï\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R$\u0010Ñ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ð\u0001R\u001d\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010È\u0001R\u001d\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u0002000I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010È\u0001R\u001d\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010È\u0001R)\u0010Õ\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R)\u0010×\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ö\u0001R\u001d\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020q0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ö\u0001R\u001d\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020O0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010È\u0001R=\u0010Ú\u0001\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Ö\u0001R\u001d\u0010Û\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010È\u0001R'\u0010Ü\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020K\u0018\u00010J0I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010È\u0001R*\u0010Ý\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020*0_0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Ð\u0001R0\u0010Þ\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/\u0012\u0004\u0012\u00020\u001a0b0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ð\u0001R?\u0010ß\u0001\u001a*\u0012&\u0012$\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010È\u0001R\u001d\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020f0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010È\u0001R\u001e\u0010á\u0001\u001a\t\u0012\u0004\u0012\u00020h0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ð\u0001R\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0I8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010È\u0001R)\u0010â\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020>0b0N8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R \u0010å\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010N8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010ã\u0001R\u001e\u0010ç\u0001\u001a\t\u0012\u0004\u0012\u00020j0æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001e\u0010é\u0001\u001a\t\u0012\u0004\u0012\u00020h0æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010è\u0001R\u001b\u0010ê\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R!\u0010ì\u0001\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010ã\u0001R\"\u0010î\u0001\u001a\u000b\u0012\u0004\u0012\u00020h\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010ð\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010º\u0001R\u0019\u0010ñ\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001¨\u0006ö\u0001"}, d2 = {"Liu/g1;", "Liu/l0;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/squareup/otto/StickyEventBus;", "bus", "Lqt/m;", "facilityManager", "", "Lau/a0;", "properties", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "", "waitTimesSortOrderRegex", "Lqm/j;", "analyticsHelper", "Lwt/m;", "travelTimeProvider", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lqt/m;Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/y0;Ljava/lang/String;Lqm/j;Lwt/m;Lcom/disney/wdpro/commons/monitor/v;)V", "", "o1", "()V", "", "y1", "()Z", "Lau/q;", "facilityFilter", "p1", "(Lau/q;)V", "q1", "B0", "C1", "z0", "trackAction", "M0", "(Ljava/lang/String;)V", "facilityName", "E0", "Lau/x;", "finderItem", "r1", "(Lau/x;)V", "a1", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categories", "v1", "(Ljava/util/List;)V", "Liu/g1$b;", "R0", "()Liu/g1$b;", "K0", "s1", "m1", "Lau/c;", "event", "e1", "(Lau/c;)V", "Lws/g;", "onSchedulesUpdate", "(Lws/g;)V", "Lwt/m$a;", "onWalkingTimeRetrieved", "(Lwt/m$a;)V", "Lqt/m$a;", "onFacilitiesByIdRetrieved", "(Lqt/m$a;)V", "ids", "H0", "Landroidx/lifecycle/r0;", "Lcom/google/common/collect/j0;", "Lcom/disney/wdpro/facility/model/Facility;", "S0", "()Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "", "x0", "()Landroidx/lifecycle/m0;", "", "w0", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "Q0", "()Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "Le80/s;", "U0", "()Lcom/google/common/collect/j0;", "I0", "A1", "P0", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "F", "Lcom/google/common/collect/k0;", "Lbp/p;", "V0", "Lkotlin/Pair;", "y0", "Lcom/google/common/collect/l0;", "D0", "Lbu/a;", "n1", "Lws/e;", "E", "Lws/i;", "G1", "Z0", "W0", "Lto/b;", "G0", "()Lto/b;", "Ljava/lang/Void;", "P", "F1", "Ljt/n;", "O0", "()Ljava/util/List;", "d1", "isOnProperty", "w1", "(Z)V", "Liu/e2;", "B1", "l1", "state", "c1", "(I)V", "slideOffset", "b1", "(F)V", "k1", "C0", "categoryListItem", "j1", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)V", "withAnalytics", "t1", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Z)V", "H", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "selectedItem", "f1", "(Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;)V", "z1", "E1", "i1", "item", "index", "N", "(Lau/x;I)V", "R", "Y0", "X0", "onCleared", "J0", "M", "()Ljava/lang/Boolean;", "Landroid/content/Context;", "Lcom/squareup/otto/StickyEventBus;", "Lqt/m;", "Ljava/util/List;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Ljava/lang/String;", "Lqm/j;", "getAnalyticsHelper", "()Lqm/j;", "Lwt/m;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "T0", "()Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "setSelectedItem", "ancestors", "Lcom/google/common/collect/l0;", "nearbyFacilities", "selectedLocations", "Lcom/google/common/collect/j0;", "currentFilterState", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "deepLinkLocation", "deepLinkCategory", "deepLinkFilterNames", "deepLinkFilterIds", "isList", "Z", "x1", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "displayListLoaderRunnable", "Ljava/lang/Runnable;", "value", "N0", "Ljava/util/concurrent/Future;", "facilitiesFetchFuture", "Ljava/util/concurrent/Future;", "refreshFinder", "Landroidx/lifecycle/r0;", "triggerOnResume", "filterStateTrigger", "locateMeClicked", "bottomSheetState", "bottomSheetSlide", "Landroidx/lifecycle/p0;", "facilityList", "Landroidx/lifecycle/p0;", "facilityListForList", "showCategorySelector", "currentCategory", "guestOnProperty", "infoWindowSelected", "Lto/b;", "facilitySelected", "scrollToTop", "filterCountUpdate", "timeTravelNeeded", "showListLoader", "selectedFacilities", "groupedFacilities", "boundsData", "clusterData", "pinStackDialogData", "charactersEvent", "waitTimesAndScheduleData", "Landroidx/lifecycle/m0;", "Lau/d0;", "waitTimesSchedulesAndFacilitiesSorter", "Landroidx/lifecycle/s0;", "waitTimesListener", "Landroidx/lifecycle/s0;", "charactersListener", "sharedPreferencesListener", "Liu/g1$b;", "waitTimesSource", "Lto/g;", "charactersSource", "Lto/g;", "isRegistered", "previousExpandedState", "I", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FinderViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,718:1\n1#2:719\n296#3,2:720\n1586#3:724\n1661#3,3:725\n777#3:728\n873#3,2:729\n37#4,2:722\n*S KotlinDebug\n*F\n+ 1 FinderViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FinderViewModel\n*L\n350#1:720,2\n504#1:724\n504#1:725,3\n218#1:728\n218#1:729,2\n424#1:722,2\n*E\n"})
public class g1 extends l0 {
    private static final String TAG = g1.class.getSimpleName();
    private final qm.j analyticsHelper;
    private com.google.common.collect.l0<String, au.x> ancestors;
    private final androidx.lifecycle.r0<Float> bottomSheetSlide;
    private final androidx.lifecycle.r0<Integer> bottomSheetState;
    private final androidx.lifecycle.p0<Pair<List<au.x>, Boolean>> boundsData;
    private final StickyEventBus bus;
    private List<? extends CategoryListItem> categories;
    private final androidx.lifecycle.p0<ws.e> charactersEvent;
    private final androidx.lifecycle.s0<ws.e> charactersListener;
    private to.g<ws.e> charactersSource;
    private final androidx.lifecycle.r0<Pair<List<au.x>, com.google.common.collect.l0<String, au.x>>> clusterData;
    private final Context context;
    private final androidx.lifecycle.r0<CategoryListItem> currentCategory;
    private FilterState currentFilterState;
    private String deepLinkCategory;
    private List<String> deepLinkFilterIds;
    private List<String> deepLinkFilterNames;
    private String deepLinkLocation;
    private final Runnable displayListLoaderRunnable;
    private Future<?> facilitiesFetchFuture;
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;
    private final androidx.lifecycle.r0<au.q> facilityFilter;
    private final androidx.lifecycle.p0<List<au.x>> facilityList;
    private final androidx.lifecycle.p0<List<au.x>> facilityListForList;
    private final qt.m facilityManager;
    private final to.b<Pair<au.x, au.q>> facilitySelected;
    private final androidx.lifecycle.r0<Integer> filterCountUpdate;
    private final androidx.lifecycle.r0<FilterState> filterStateTrigger;
    private final androidx.lifecycle.p0<com.google.common.collect.k0<bp.p, au.x>> groupedFacilities;
    private final androidx.lifecycle.r0<Boolean> guestOnProperty;
    private final Handler handler;
    private final to.b<Pair<au.x, au.q>> infoWindowSelected;
    private boolean isList;
    private boolean isRegistered;
    private final androidx.lifecycle.r0<Boolean> locateMeClicked;
    private List<au.x> nearbyFacilities;
    private final androidx.lifecycle.r0<PinStackDialogData> pinStackDialogData;
    private int previousExpandedState;
    private final List<au.a0> properties;
    private final com.disney.wdpro.commons.monitor.v reachabilityMonitor;
    private final androidx.lifecycle.r0<Unit> refreshFinder;
    private final to.b<Void> scrollToTop;
    private androidx.lifecycle.r0<com.google.common.collect.j0<Facility>> selectedFacilities;
    private FinderClusterItem selectedItem;
    private com.google.common.collect.j0<e80.s> selectedLocations;
    private b sharedPreferencesListener;
    private final androidx.lifecycle.r0<Boolean> showCategorySelector;
    private final androidx.lifecycle.r0<Boolean> showListLoader;
    private final to.b<Pair<List<au.x>, com.google.common.collect.l0<String, au.x>>> timeTravelNeeded;
    private final wt.m travelTimeProvider;
    private final androidx.lifecycle.r0<Unit> triggerOnResume;
    private final androidx.lifecycle.m0<Pair<ws.i, ws.g>> waitTimesAndScheduleData;
    private final androidx.lifecycle.s0<ws.i> waitTimesListener;
    private final androidx.lifecycle.m0<au.d0> waitTimesSchedulesAndFacilitiesSorter;
    private final String waitTimesSortOrderRegex;
    private androidx.lifecycle.m0<ws.i> waitTimesSource;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Liu/g1$b;", "Landroidx/lifecycle/r0;", "", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "key", "onSharedPreferenceChanged", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends androidx.lifecycle.r0<Unit> implements SharedPreferences.OnSharedPreferenceChangeListener {
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            if (Intrinsics.areEqual(FilterSelections.INSTANCE.a(), key)) {
                postValue(Unit.INSTANCE);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Inject
    public g1(Context context, StickyEventBus stickyEventBus, qt.m mVar, List<au.a0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, @Named("WaitTimesSortingRegex") String str, qm.j jVar, wt.m mVar2, com.disney.wdpro.commons.monitor.v vVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(mVar, "facilityManager");
        Intrinsics.checkNotNullParameter(list, "properties");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mVar2, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.context = context;
        this.bus = stickyEventBus;
        this.facilityManager = mVar;
        this.properties = list;
        this.facilityConfig = y0Var;
        this.waitTimesSortOrderRegex = str;
        this.analyticsHelper = jVar;
        this.travelTimeProvider = mVar2;
        this.reachabilityMonitor = vVar;
        this.handler = new Handler();
        this.displayListLoaderRunnable = new Runnable() { // from class: iu.m0
            @Override // java.lang.Runnable
            public final void run() {
                g1.F0(this.a);
            }
        };
        this.categories = CollectionsKt.emptyList();
        androidx.lifecycle.r0<Unit> r0Var = new androidx.lifecycle.r0<>();
        this.refreshFinder = r0Var;
        androidx.lifecycle.r0<Unit> r0Var2 = new androidx.lifecycle.r0<>();
        this.triggerOnResume = r0Var2;
        this.filterStateTrigger = new androidx.lifecycle.r0<>();
        this.locateMeClicked = new androidx.lifecycle.r0<>();
        androidx.lifecycle.r0<Integer> r0Var3 = new androidx.lifecycle.r0<>();
        this.bottomSheetState = r0Var3;
        this.bottomSheetSlide = new androidx.lifecycle.r0<>();
        androidx.lifecycle.p0<List<au.x>> p0Var = new androidx.lifecycle.p0<>();
        this.facilityList = p0Var;
        androidx.lifecycle.p0<List<au.x>> p0Var2 = new androidx.lifecycle.p0<>();
        this.facilityListForList = p0Var2;
        this.showCategorySelector = new androidx.lifecycle.r0<>();
        this.currentCategory = new androidx.lifecycle.r0<>();
        androidx.lifecycle.r0<Boolean> r0Var4 = new androidx.lifecycle.r0<>();
        this.guestOnProperty = r0Var4;
        this.infoWindowSelected = new to.b<>();
        this.facilitySelected = new to.b<>();
        this.scrollToTop = new to.b<>();
        androidx.lifecycle.r0<Integer> r0Var5 = new androidx.lifecycle.r0<>();
        this.filterCountUpdate = r0Var5;
        this.timeTravelNeeded = new to.b<>();
        androidx.lifecycle.r0<Boolean> r0VarB = to.k.b(p0Var2, new Function1() { // from class: iu.d1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g1.D1(this.a, (List) obj));
            }
        });
        Intrinsics.checkNotNull(r0VarB, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        this.showListLoader = r0VarB;
        this.selectedFacilities = new androidx.lifecycle.r0<>();
        androidx.lifecycle.p0<com.google.common.collect.k0<bp.p, au.x>> p0Var3 = new androidx.lifecycle.p0<>();
        this.groupedFacilities = p0Var3;
        androidx.lifecycle.p0<Pair<List<au.x>, Boolean>> p0Var4 = new androidx.lifecycle.p0<>();
        this.boundsData = p0Var4;
        this.clusterData = new androidx.lifecycle.r0<>();
        this.pinStackDialogData = new androidx.lifecycle.r0<>();
        this.charactersEvent = new androidx.lifecycle.p0<>();
        androidx.lifecycle.r0<au.q> r0Var6 = new androidx.lifecycle.r0<>();
        this.facilityFilter = r0Var6;
        androidx.lifecycle.m0<Pair<ws.i, ws.g>> m0VarC = to.j.INSTANCE.c(CollectionsKt.listOf(new androidx.lifecycle.r0[]{L(), K()}), new Function1() { // from class: iu.e1
            public final Object invoke(Object obj) {
                return g1.H1((List) obj);
            }
        });
        this.waitTimesAndScheduleData = m0VarC;
        androidx.lifecycle.m0<au.d0> m0VarB = to.k.b(m0VarC, new Function1() { // from class: iu.f1
            public final Object invoke(Object obj) {
                return g1.J1(this.a, (Pair) obj);
            }
        });
        this.waitTimesSchedulesAndFacilitiesSorter = m0VarB;
        this.waitTimesListener = new androidx.lifecycle.s0() { // from class: iu.n0
            public final void onChanged(Object obj) {
                g1.I1(this.a, (ws.i) obj);
            }
        };
        this.charactersListener = new androidx.lifecycle.s0() { // from class: iu.o0
            public final void onChanged(Object obj) {
                g1.A0(this.a, (ws.e) obj);
            }
        };
        r0Var3.setValue(5);
        r0Var4.setValue(Boolean.FALSE);
        r0Var5.setValue(0);
        p0Var.addSource(m0VarB, new c(new Function1() { // from class: iu.p0
            public final Object invoke(Object obj) {
                return g1.n0(this.a, (au.d0) obj);
            }
        }));
        p0Var4.addSource(p0Var, new c(new Function1() { // from class: iu.q0
            public final Object invoke(Object obj) {
                return g1.o0(this.a, (List) obj);
            }
        }));
        p0Var3.addSource(p0Var4, new c(new Function1() { // from class: iu.r0
            public final Object invoke(Object obj) {
                return g1.p0(this.a, (Pair) obj);
            }
        }));
        p0Var2.addSource(androidx.lifecycle.q1.i(r0Var2, new Function1() { // from class: iu.s0
            public final Object invoke(Object obj) {
                return g1.q0(this.a, (Unit) obj);
            }
        }), new c(new Function1() { // from class: iu.x0
            public final Object invoke(Object obj) {
                return g1.r0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        p0Var2.addSource(androidx.lifecycle.q1.i(r0Var, new Function1() { // from class: iu.y0
            public final Object invoke(Object obj) {
                return g1.s0(this.a, (Unit) obj);
            }
        }), new c(new Function1() { // from class: iu.z0
            public final Object invoke(Object obj) {
                return g1.t0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        p0Var2.addSource(androidx.lifecycle.q1.i(r0Var6, new Function1() { // from class: iu.a1
            public final Object invoke(Object obj) {
                return g1.u0(this.a, (au.q) obj);
            }
        }), new c(new Function1() { // from class: iu.b1
            public final Object invoke(Object obj) {
                return g1.v0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        b bVarR0 = R0();
        if (bVarR0 != null) {
            this.sharedPreferencesListener = bVarR0;
            bp.x.k(context).registerOnSharedPreferenceChangeListener(this.sharedPreferencesListener);
            b bVar = this.sharedPreferencesListener;
            Intrinsics.checkNotNull(bVar);
            p0Var2.addSource(bVar, new c(new Function1() { // from class: iu.c1
                public final Object invoke(Object obj) {
                    return g1.d0(this.a, (Unit) obj);
                }
            }));
        }
        this.previousExpandedState = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(g1 g1Var, ws.e eVar) {
        List listEmptyList;
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(eVar, "event");
        g1Var.facilityManager.m(TAG, Facility.FacilityDataType.THEME_PARK);
        androidx.lifecycle.p0<List<au.x>> p0Var = g1Var.facilityList;
        com.google.common.collect.k<String, au.x> kVarF = eVar.f();
        if (kVarF == null || (collectionValues = kVarF.values()) == null || (listEmptyList = CollectionsKt.toList(collectionValues)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        p0Var.setValue(listEmptyList);
        g1Var.handler.removeCallbacks(g1Var.displayListLoaderRunnable);
        g1Var.showListLoader.setValue(Boolean.FALSE);
        g1Var.charactersEvent.setValue(eVar);
    }

    private final void B0() {
        L().setValue((Object) null);
        this.handler.removeCallbacks(this.displayListLoaderRunnable);
    }

    private final void C1() {
        M0(!a1() ? "Show_List_View" : "MapView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D1(g1 g1Var, List list) {
        g1Var.handler.removeCallbacks(g1Var.displayListLoaderRunnable);
        return false;
    }

    private final void E0(String facilityName) {
        HashMap map = new HashMap();
        map.put("entity.type", facilityName);
        map.put("view.type", ps.e.INSTANCE.b(a1()));
        this.analyticsHelper.d("content/finder", getClass().getSimpleName(), map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(g1 g1Var) {
        g1Var.showListLoader.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair H1(List list) {
        Intrinsics.checkNotNullParameter(list, "results");
        Object obj = list.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.WaitTimesEvent");
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.SchedulesEvent");
        return new Pair((ws.i) obj, (ws.g) obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(g1 g1Var, ws.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "event");
        g1Var.L().setValue(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final au.d0 J1(g1 g1Var, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "waitTimesAndSchedules");
        CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.WAIT_TIMES;
        CategoryListItem categoryListItem = (CategoryListItem) g1Var.currentCategory.getValue();
        if (clientPopulated == (categoryListItem != null ? categoryListItem.getClientPopulated() : null)) {
            return new au.d0(g1Var.waitTimesSortOrderRegex, (ws.i) pair.getFirst(), (ws.g) pair.getSecond());
        }
        return null;
    }

    private final void M0(String trackAction) {
        qm.j jVar = this.analyticsHelper;
        ps.e.Companion companion = ps.e.INSTANCE;
        Map.Entry<String, String> entryA = companion.a();
        Map.Entry<String, String> entryK = com.google.common.collect.v0.k("view.type", companion.b(a1()));
        CategoryListItem categoryListItemP0 = P0();
        jVar.e(trackAction, entryA, entryK, com.google.common.collect.v0.k("entity.type", categoryListItemP0 != null ? categoryListItemP0.getName() : null));
    }

    private final boolean a1() {
        Integer num = (Integer) this.bottomSheetState.getValue();
        return num == null || num.intValue() != 5;
    }

    public static Unit d0(g1 g1Var, Unit unit) {
        androidx.lifecycle.r0<Unit> r0Var = g1Var.refreshFinder;
        Unit unit2 = Unit.INSTANCE;
        r0Var.setValue(unit2);
        return unit2;
    }

    public static bp.p g0(au.x xVar) {
        if (xVar != null) {
            return new bp.p(xVar.getLatitude(), xVar.getLongitude());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g1(FinderClusterItem finderClusterItem, List list, au.x xVar) {
        return xVar != null && Math.abs(finderClusterItem.b().getLatitude() - xVar.getLatitude()) <= 1.0E-4d && Math.abs(finderClusterItem.b().getLongitude() - xVar.getLongitude()) <= 1.0E-4d && !list.contains(xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static bp.p i0(Function1 function1, Object obj) {
        return (bp.p) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(g1 g1Var, au.d0 d0Var) {
        List<? extends au.x> list;
        if (d0Var != null && (list = (List) g1Var.facilityList.getValue()) != null) {
            List<au.x> listSort = d0Var.sort(list);
            g1Var.facilityList.setValue(listSort);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSort) {
                if (((au.x) obj).getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
                    arrayList.add(obj);
                }
            }
            g1Var.facilityListForList.setValue(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(g1 g1Var, List list) {
        List<au.x> listD = ns.d.d(list);
        if (listD != null) {
            Pair pair = (Pair) g1Var.boundsData.getValue();
            if (Intrinsics.areEqual(listD, pair != null ? (List) pair.getFirst() : null)) {
                return Unit.INSTANCE;
            }
        }
        g1Var.nearbyFacilities = new ArrayList();
        g1Var.ancestors = ns.d.h(list);
        g1Var.boundsData.setValue(new Pair(listD, Boolean.valueOf(g1Var.y1())));
        return Unit.INSTANCE;
    }

    private final void o1() {
        Object next;
        Iterator<T> it = this.categories.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CategoryListItem) next).getId(), this.deepLinkCategory));
        CategoryListItem categoryListItem = (CategoryListItem) next;
        this.deepLinkCategory = null;
        if (categoryListItem != null) {
            this.currentCategory.setValue(categoryListItem);
            String name = categoryListItem.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            E0(name);
            String str = this.deepLinkLocation;
            if (str == null && this.deepLinkFilterNames == null && this.deepLinkFilterIds == null) {
                this.refreshFinder.setValue(Unit.INSTANCE);
                return;
            }
            qt.m mVar = this.facilityManager;
            List<String> listListOf = CollectionsKt.listOf(str);
            List<String> listEmptyList = this.deepLinkFilterNames;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<String> listEmptyList2 = this.deepLinkFilterIds;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            mVar.y(listListOf, listEmptyList, listEmptyList2);
            this.deepLinkLocation = null;
            this.deepLinkFilterNames = null;
            this.deepLinkFilterIds = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(g1 g1Var, Pair pair) {
        androidx.lifecycle.p0<com.google.common.collect.k0<bp.p, au.x>> p0Var = g1Var.groupedFacilities;
        Intrinsics.checkNotNull(pair);
        Iterable iterable = (Iterable) pair.getFirst();
        final Function1 function1 = new Function1() { // from class: iu.t0
            public final Object invoke(Object obj) {
                return g1.g0((au.x) obj);
            }
        };
        p0Var.setValue(com.google.common.collect.y0.b(iterable, new com.google.common.base.h() { // from class: iu.u0
            public final Object apply(Object obj) {
                return g1.i0(function1, obj);
            }
        }));
        return Unit.INSTANCE;
    }

    private final void p1(au.q facilityFilter) {
        to.g<ws.e> gVar = this.charactersSource;
        if (gVar != null) {
            this.charactersEvent.removeSource(gVar);
        }
        au.q qVarH = new au.q.a(facilityFilter).k(au.e.CHARACTERS).h();
        gu.f fVarT = this.facilityManager.t(qVarH, this.properties, qVarH.F1());
        Intrinsics.checkNotNullExpressionValue(fVarT, "lookupCharacters(...)");
        to.g<ws.e> gVarE = to.k.e(fVarT, false, 1, null);
        this.charactersSource = gVarE;
        if (gVarE != null) {
            this.charactersEvent.addSource(gVarE, this.charactersListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 q0(g1 g1Var, Unit unit) {
        return new to.a(g1Var.facilityManager.w());
    }

    private final void q1() {
        if (this.waitTimesSource == null) {
            gu.o0 o0VarI = this.facilityManager.i();
            this.waitTimesSource = o0VarI;
            if (o0VarI != null) {
                L().addSource(o0VarI, this.waitTimesListener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(g1 g1Var, com.disney.wdpro.commons.t tVar) {
        if (tVar != null && tVar.isSuccess()) {
            Object payload = tVar.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            List<? extends CategoryListItem> list = (List) payload;
            g1Var.categories = list;
            if (g1Var.deepLinkCategory != null && !list.isEmpty()) {
                g1Var.o1();
            }
            g1Var.v1(g1Var.categories);
        }
        return Unit.INSTANCE;
    }

    private final void r1(au.x finderItem) {
        String strJ;
        List listSplit$default;
        if (finderItem.F1().getType() == au.w.a.DINING) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("link.category", "Finder");
            linkedHashMap.put("page.detailname", finderItem.getName());
            String id = finderItem.getId();
            String str = (id == null || (listSplit$default = StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0);
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("onesourceid", str);
            linkedHashMap.put("view.type", "List");
            ws.i iVar = (ws.i) S().getValue();
            if (iVar != null && (strJ = iVar.j(finderItem)) != null) {
                str2 = strJ;
            }
            linkedHashMap.put("search.window", str2);
            this.analyticsHelper.b("Choose_DINING", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 s0(g1 g1Var, Unit unit) {
        CategoryListItem categoryListItem = (CategoryListItem) g1Var.currentCategory.getValue();
        if (categoryListItem != null) {
            return new to.a(g1Var.facilityManager.h(categoryListItem));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(g1 g1Var, com.disney.wdpro.commons.t tVar) {
        au.q facilityFilter;
        if (tVar != null && tVar.isSuccess()) {
            FilterState filterState = (FilterState) tVar.getPayload();
            g1Var.currentFilterState = filterState;
            g1Var.selectedLocations = filterState != null ? filterState.e() : null;
            FilterState filterState2 = g1Var.currentFilterState;
            if (filterState2 != null && (facilityFilter = filterState2.getFacilityFilter()) != null) {
                g1Var.filterCountUpdate.setValue(Integer.valueOf(facilityFilter.h()));
                androidx.lifecycle.r0<au.q> r0Var = g1Var.facilityFilter;
                if (!g1Var.K0()) {
                    facilityFilter = new au.q.a().h();
                }
                r0Var.setValue(facilityFilter);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 u0(g1 g1Var, au.q qVar) {
        com.google.common.util.concurrent.p pVarG;
        g1Var.handler.postDelayed(g1Var.displayListLoaderRunnable, 500L);
        Future<?> future = g1Var.facilitiesFetchFuture;
        if (future != null && !future.isDone() && !future.isCancelled()) {
            future.cancel(true);
        }
        Object value = g1Var.currentCategory.getValue();
        Intrinsics.checkNotNull(value);
        CategoryListItem categoryListItem = (CategoryListItem) value;
        if (CategoryListItem.ClientPopulated.CHARACTERS == categoryListItem.getClientPopulated()) {
            Intrinsics.checkNotNull(qVar);
            g1Var.p1(qVar);
            pVarG = com.google.common.util.concurrent.i.d(g1Var.charactersSource);
        } else {
            pVarG = g1Var.facilityManager.g(categoryListItem, qVar);
        }
        g1Var.facilitiesFetchFuture = pVarG;
        return new to.a(pVarG);
    }

    public static /* synthetic */ void u1(g1 g1Var, CategoryListItem categoryListItem, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCategory");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        g1Var.t1(categoryListItem, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(g1 g1Var, com.disney.wdpro.commons.t tVar) {
        to.g<ws.e> gVar;
        if (tVar != null) {
            if (tVar.isSuccess()) {
                CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.CHARACTERS;
                CategoryListItem categoryListItem = (CategoryListItem) g1Var.currentCategory.getValue();
                if (clientPopulated != (categoryListItem != null ? categoryListItem.getClientPopulated() : null) && (gVar = g1Var.charactersSource) != null) {
                    gVar.e(true);
                }
                g1Var.handler.removeCallbacks(g1Var.displayListLoaderRunnable);
                if (!(tVar.getPayload() instanceof to.g)) {
                    Object payload = tVar.getPayload();
                    Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.CategoryFacilities");
                    g1Var.e1((CategoryFacilities) payload);
                }
            } else if (!(tVar.getThrowable() instanceof CancellationException)) {
                g1Var.facilityList.setValue(CollectionsKt.emptyList());
                g1Var.facilityListForList.setValue(CollectionsKt.emptyList());
            }
        }
        return Unit.INSTANCE;
    }

    private final boolean y1() {
        com.google.common.collect.j0<e80.s> j0Var = this.selectedLocations;
        return j0Var != null && j0Var.size() > 0;
    }

    private final void z0() {
        M0("Filter_Category");
    }

    public final androidx.lifecycle.m0<Boolean> A1() {
        return this.showCategorySelector;
    }

    @Override // iu.l0
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public to.b<ListError> Q() {
        return new to.b<>();
    }

    public final void C0() {
        Object value = this.bottomSheetState.getValue();
        Intrinsics.checkNotNull(value);
        this.previousExpandedState = ((Number) value).intValue();
        this.bottomSheetState.setValue(5);
    }

    public final androidx.lifecycle.m0<Pair<List<au.x>, com.google.common.collect.l0<String, au.x>>> D0() {
        return this.clusterData;
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<ws.e> E() {
        return this.charactersEvent;
    }

    public final void E1() {
        androidx.lifecycle.r0<PinStackDialogData> r0Var = this.pinStackDialogData;
        List<au.x> list = this.nearbyFacilities;
        ws.i iVar = (ws.i) L().getValue();
        ws.g gVar = (ws.g) K().getValue();
        com.google.common.collect.l0<String, au.x> l0Var = this.ancestors;
        Object value = this.facilityFilter.getValue();
        Intrinsics.checkNotNull(value);
        r0Var.setValue(new PinStackDialogData(list, iVar, gVar, l0Var, (au.q) value));
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<CategoryListItem> F() {
        return this.currentCategory;
    }

    public final to.b<Pair<List<au.x>, com.google.common.collect.l0<String, au.x>>> F1() {
        return this.timeTravelNeeded;
    }

    @Override // iu.l0
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public to.b<Pair<au.x, au.q>> G() {
        return this.facilitySelected;
    }

    public final androidx.lifecycle.m0<Pair<ws.i, ws.g>> G1() {
        return this.waitTimesAndScheduleData;
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<List<au.x>> H() {
        return this.facilityListForList;
    }

    public final void H0(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.facilityManager.c(ids);
    }

    public final androidx.lifecycle.m0<Integer> I0() {
        return this.filterCountUpdate;
    }

    public final void J0() {
        M0("Filter");
    }

    public boolean K0() {
        return true;
    }

    @Override // iu.l0
    public Boolean M() {
        Integer num = (Integer) this.bottomSheetState.getValue();
        return Boolean.valueOf(num != null && num.intValue() == 3);
    }

    @Override // iu.l0
    public void N(au.x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        to.b<Pair<au.x, au.q>> bVar = this.facilitySelected;
        Object value = this.facilityFilter.getValue();
        Intrinsics.checkNotNull(value);
        bVar.setValue(new Pair<>(item, value));
        r1(item);
    }

    public final List<CategoryListItem> N0() {
        return this.categories;
    }

    public final List<FacilityTypeUIModel> O0() {
        List<? extends CategoryListItem> list = this.categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new FacilityTypeUIModel((CategoryListItem) it.next()));
        }
        return arrayList;
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<Void> P() {
        return this.scrollToTop;
    }

    public CategoryListItem P0() {
        return (CategoryListItem) this.currentCategory.getValue();
    }

    /* JADX INFO: renamed from: Q0, reason: from getter */
    public final FilterState getCurrentFilterState() {
        return this.currentFilterState;
    }

    @Override // iu.l0
    public androidx.lifecycle.m0<Boolean> R() {
        return this.showListLoader;
    }

    public b R0() {
        return new b();
    }

    public final androidx.lifecycle.r0<com.google.common.collect.j0<Facility>> S0() {
        return this.selectedFacilities;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final FinderClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    public final com.google.common.collect.j0<e80.s> U0() {
        return this.selectedLocations;
    }

    public final androidx.lifecycle.m0<com.google.common.collect.k0<bp.p, au.x>> V0() {
        return this.groupedFacilities;
    }

    public final androidx.lifecycle.m0<Pair<au.x, au.q>> W0() {
        return this.infoWindowSelected;
    }

    public final boolean X0() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    public final boolean Y0() {
        com.google.common.collect.w0<e80.r, e80.s> w0VarD;
        FilterState currentFilterState = getCurrentFilterState();
        return ((currentFilterState == null || (w0VarD = currentFilterState.d()) == null) ? 0 : w0VarD.size()) > 0;
    }

    public final androidx.lifecycle.m0<Boolean> Z0() {
        return this.guestOnProperty;
    }

    public final void b1(float slideOffset) {
        this.bottomSheetSlide.setValue(Float.valueOf(slideOffset));
    }

    public final void c1(int state) {
        if (state == 3 || state == 4 || state == 5) {
            this.bottomSheetState.setValue(Integer.valueOf(state));
        }
    }

    public final void d1() {
        this.triggerOnResume.setValue(Unit.INSTANCE);
        this.showCategorySelector.setValue(Boolean.FALSE);
    }

    public final void e1(CategoryFacilities event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Facility.FacilityDataType> listD = event.d();
        q1();
        qt.m mVar = this.facilityManager;
        String str = TAG;
        Facility.FacilityDataType[] facilityDataTypeArr = (Facility.FacilityDataType[]) listD.toArray(new Facility.FacilityDataType[0]);
        mVar.m(str, (Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
        this.facilityList.setValue(event.c());
        this.facilityListForList.setValue(event.b());
    }

    public final void f1(final FinderClusterItem selectedItem) {
        this.selectedItem = selectedItem;
        if (selectedItem == null) {
            this.clusterData.setValue((Object) null);
            List<au.x> list = this.nearbyFacilities;
            if (list != null) {
                list.clear();
                return;
            }
            return;
        }
        final List<au.x> list2 = this.nearbyFacilities;
        if (list2 != null) {
            list2.clear();
            List<au.x> listO1 = selectedItem.o1();
            Intrinsics.checkNotNullExpressionValue(listO1, "getFacilities(...)");
            list2.addAll(listO1);
            com.google.common.collect.k0 k0Var = (com.google.common.collect.k0) this.groupedFacilities.getValue();
            if (k0Var != null) {
                com.google.common.collect.x xVarM = com.google.common.collect.x.m(k0Var.C());
                final Function1 function1 = new Function1() { // from class: iu.v0
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(g1.g1(selectedItem, list2, (au.x) obj));
                    }
                };
                xVarM.i(new com.google.common.base.q() { // from class: iu.w0
                    public final boolean apply(Object obj) {
                        return g1.h1(function1, obj);
                    }
                }).h(list2);
                if (list2.size() == 1 && (list2.get(0) instanceof au.v)) {
                    au.x xVar = list2.get(0);
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
                    au.v vVar = (au.v) xVar;
                    vVar.k(null);
                    this.travelTimeProvider.b(vVar);
                }
            }
        }
        this.clusterData.setValue(new Pair(this.nearbyFacilities, this.ancestors));
    }

    public final void i1() {
        FinderClusterItem finderClusterItem = this.selectedItem;
        if (finderClusterItem != null) {
            to.b<Pair<au.x, au.q>> bVar = this.infoWindowSelected;
            au.x xVarX = finderClusterItem.X();
            Object value = this.facilityFilter.getValue();
            Intrinsics.checkNotNull(value);
            bVar.setValue(new Pair<>(xVarX, value));
        }
    }

    public final void j1(CategoryListItem categoryListItem) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        this.triggerOnResume.setValue(Unit.INSTANCE);
        u1(this, categoryListItem, false, 2, null);
        z0();
        this.showCategorySelector.setValue(Boolean.FALSE);
    }

    public final void k1() {
        C0();
    }

    public final void l1() {
        C1();
        Integer num = (Integer) this.bottomSheetState.getValue();
        if (num == null || num.intValue() != 5) {
            C0();
        } else {
            this.scrollToTop.call();
            this.bottomSheetState.setValue(4);
        }
    }

    public final void m1() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
    }

    public final androidx.lifecycle.m0<PinStackDialogData> n1() {
        return this.pinStackDialogData;
    }

    protected void onCleared() {
        B0();
        super.onCleared();
    }

    @Subscribe
    public final void onFacilitiesByIdRetrieved(qt.m.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.selectedFacilities.setValue(com.google.common.collect.j0.q((Collection) event.getPayload()));
    }

    @Subscribe
    public void onSchedulesUpdate(ws.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.a(), TAG)) {
            K().setValue(event);
        }
    }

    @Subscribe
    public final void onWalkingTimeRetrieved(wt.m.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<au.x> list = this.nearbyFacilities;
        if (list != null && event.b() && list.size() == 1 && (list.get(0) instanceof au.v)) {
            au.x xVar = list.get(0);
            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
            ((au.v) xVar).k(event.getTravelTimeInMinutes());
            this.timeTravelNeeded.setValue(new Pair<>(list, this.ancestors));
        }
    }

    public final void s1() {
        if (!this.isRegistered) {
            this.bus.register(this);
            this.isRegistered = true;
        }
        this.triggerOnResume.setValue(Unit.INSTANCE);
    }

    public final void t1(CategoryListItem categoryListItem, boolean withAnalytics) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        this.currentCategory.setValue(categoryListItem);
        this.refreshFinder.setValue(Unit.INSTANCE);
        if (withAnalytics) {
            String name = categoryListItem.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            E0(name);
        }
    }

    public void v1(List<? extends CategoryListItem> categories) {
        Object next;
        Intrinsics.checkNotNullParameter(categories, "categories");
        if (this.currentCategory.getValue() != null || categories.isEmpty()) {
            return;
        }
        Iterator<T> it = categories.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((CategoryListItem) next).isDefaultCategory());
        CategoryListItem categoryListItem = (CategoryListItem) next;
        if (categoryListItem == null) {
            categoryListItem = categories.get(0);
        }
        u1(this, categoryListItem, false, 2, null);
    }

    public final androidx.lifecycle.m0<Float> w0() {
        return this.bottomSheetSlide;
    }

    public final void w1(boolean isOnProperty) {
        this.guestOnProperty.setValue(Boolean.valueOf(isOnProperty));
    }

    public final androidx.lifecycle.m0<Integer> x0() {
        return this.bottomSheetState;
    }

    public final void x1(boolean z) {
        this.isList = z;
    }

    public final androidx.lifecycle.m0<Pair<List<au.x>, Boolean>> y0() {
        return this.boundsData;
    }

    public final boolean z1() {
        FinderClusterItem finderClusterItem;
        List<au.x> list = this.nearbyFacilities;
        return list != null && (((finderClusterItem = this.selectedItem) != null && finderClusterItem.a()) || list.size() > 1);
    }
}

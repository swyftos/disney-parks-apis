package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.fragments.finder.FacilityTypeUIModel;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterSelections;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.CategoryFacilities;
import hp.PinStackDialogData;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 ó\u00012\u00020\u0001:\u0004ô\u0001õ\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u0019J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\u0019J\u000f\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010\u0019J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010'J\u0017\u0010,\u001a\u00020\u00172\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\u001cJ\u001d\u00102\u001a\u00020\u00172\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b7\u0010\u001cJ\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010\u0019J\r\u00109\u001a\u00020\u0017¢\u0006\u0004\b9\u0010\u0019J\u0015\u0010<\u001a\u00020\u00172\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00172\u0006\u0010;\u001a\u00020>H\u0017¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00172\u0006\u0010;\u001a\u00020AH\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00172\u0006\u0010;\u001a\u00020DH\u0007¢\u0006\u0004\bE\u0010FJ\u001b\u0010H\u001a\u00020\u00172\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0/¢\u0006\u0004\bH\u00103J\u001b\u0010L\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020K\u0018\u00010J0I¢\u0006\u0004\bL\u0010MJ\u0013\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bP\u0010QJ\u0013\u0010S\u001a\b\u0012\u0004\u0012\u00020R0N¢\u0006\u0004\bS\u0010QJ\u000f\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010J¢\u0006\u0004\bX\u0010YJ\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bZ\u0010QJ\u0013\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001a0N¢\u0006\u0004\b[\u0010QJ\u0011\u0010\\\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\b\u0012\u0004\u0012\u0002000NH\u0016¢\u0006\u0004\b^\u0010QJ\u001f\u0010a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020*0_0N¢\u0006\u0004\ba\u0010QJ%\u0010c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/\u0012\u0004\u0012\u00020\u001a0b0N¢\u0006\u0004\bc\u0010QJ5\u0010e\u001a*\u0012&\u0012$\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0N¢\u0006\u0004\be\u0010QJ\u0013\u0010g\u001a\b\u0012\u0004\u0012\u00020f0N¢\u0006\u0004\bg\u0010QJ\u0015\u0010i\u001a\b\u0012\u0004\u0012\u00020h0NH\u0016¢\u0006\u0004\bi\u0010QJ\u001f\u0010k\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020>0b0N¢\u0006\u0004\bk\u0010QJ\u0013\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001a0N¢\u0006\u0004\bl\u0010QJ\u001f\u0010m\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0N¢\u0006\u0004\bm\u0010QJ!\u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0nH\u0016¢\u0006\u0004\bo\u0010pJ\u0015\u0010r\u001a\b\u0012\u0004\u0012\u00020q0NH\u0016¢\u0006\u0004\br\u0010QJ3\u0010s\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0n¢\u0006\u0004\bs\u0010pJ\u0013\u0010u\u001a\b\u0012\u0004\u0012\u00020t0/¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020\u0017¢\u0006\u0004\bw\u0010\u0019J\u0015\u0010y\u001a\u00020\u00172\u0006\u0010x\u001a\u00020\u001a¢\u0006\u0004\by\u0010zJ\u0015\u0010|\u001a\b\u0012\u0004\u0012\u00020{0nH\u0016¢\u0006\u0004\b|\u0010pJ\r\u0010}\u001a\u00020\u0017¢\u0006\u0004\b}\u0010\u0019J\u0016\u0010\u007f\u001a\u00020\u00172\u0006\u0010~\u001a\u00020O¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0082\u0001\u001a\u00020\u00172\u0007\u0010\u0081\u0001\u001a\u00020R¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0084\u0001\u0010\u0019J\u000f\u0010\u0085\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0085\u0001\u0010\u0019J\u0019\u0010\u0087\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u000200¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J$\u0010\u008a\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u0002002\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u001a¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001d\u0010\u008c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/0NH\u0016¢\u0006\u0005\b\u008c\u0001\u0010QJ\u001c\u0010\u008f\u0001\u001a\u00020\u00172\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u0091\u0001\u0010\u001cJ\u000f\u0010\u0092\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0092\u0001\u0010\u0019J\u000f\u0010\u0093\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0093\u0001\u0010\u0019J$\u0010\u0096\u0001\u001a\u00020\u00172\u0007\u0010\u0094\u0001\u001a\u00020*2\u0007\u0010\u0095\u0001\u001a\u00020OH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0017\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0NH\u0016¢\u0006\u0005\b\u0098\u0001\u0010QJ\u000f\u0010\u0099\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u0099\u0001\u0010\u001cJ\u000f\u0010\u009a\u0001\u001a\u00020\u001a¢\u0006\u0005\b\u009a\u0001\u0010\u001cJ\u0011\u0010\u009b\u0001\u001a\u00020\u0017H\u0014¢\u0006\u0005\b\u009b\u0001\u0010\u0019J\u000f\u0010\u009c\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u009c\u0001\u0010\u0019J\u0014\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u009f\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010 \u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¡\u0001R\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010¢\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010£\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¤\u0001R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0005\b\u0010\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010¨\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010©\u0001R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010\u0090\u0001R'\u0010®\u0001\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R!\u0010°\u0001\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¢\u0001R!\u0010±\u0001\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¤\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010¤\u0001R!\u0010·\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¢\u0001R!\u0010¸\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¢\u0001R'\u0010¹\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\b¹\u0001\u0010\u001c\"\u0005\b»\u0001\u0010zR\u0018\u0010½\u0001\u001a\u00030¼\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R3\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\r\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u0002000/8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b1\u0010¢\u0001\u001a\u0005\bÃ\u0001\u0010vR \u0010Å\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001d\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001d\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u001d\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020T0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010È\u0001R\u001d\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010È\u0001R\u001d\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020O0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010È\u0001R\u001d\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020R0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010È\u0001R$\u0010Ï\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R$\u0010Ñ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ð\u0001R\u001d\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010È\u0001R\u001d\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u0002000I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010È\u0001R\u001d\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010È\u0001R)\u0010Õ\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R)\u0010×\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001d0b0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ö\u0001R\u001d\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020q0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ö\u0001R\u001d\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020O0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010È\u0001R=\u0010Ú\u0001\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Ö\u0001R\u001d\u0010Û\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010È\u0001R'\u0010Ü\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020K\u0018\u00010J0I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010È\u0001R*\u0010Ý\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020*0_0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Ð\u0001R0\u0010Þ\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0/\u0012\u0004\u0012\u00020\u001a0b0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ð\u0001R?\u0010ß\u0001\u001a*\u0012&\u0012$\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*\u0018\u00010d0b0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010È\u0001R\u001d\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020f0I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010È\u0001R\u001e\u0010á\u0001\u001a\t\u0012\u0004\u0012\u00020h0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ð\u0001R\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0I8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010È\u0001R)\u0010â\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020>0b0N8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R \u0010å\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010N8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010ã\u0001R\u001e\u0010ç\u0001\u001a\t\u0012\u0004\u0012\u00020j0æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001e\u0010é\u0001\u001a\t\u0012\u0004\u0012\u00020h0æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010è\u0001R\u001b\u0010ê\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R!\u0010ì\u0001\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010ã\u0001R\"\u0010î\u0001\u001a\u000b\u0012\u0004\u0012\u00020h\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010ð\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010º\u0001R\u0019\u0010ñ\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001¨\u0006ö\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/g1;", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "Landroid/content/Context;", "context", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "", "Lgp/b0;", "properties", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "", "waitTimesSortOrderRegex", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "travelTimeProvider", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/p;Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/y0;Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/facilityui/maps/provider/m;Lcom/disney/wdpro/commons/monitor/v;)V", "", "e1", "()V", "", "n1", "()Z", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "f1", "(Lgp/q;)V", "g1", "p0", "r1", "n0", "trackAction", "z0", "(Ljava/lang/String;)V", "facilityName", "s0", "Lgp/x;", "finderItem", "h1", "(Lgp/x;)V", "O0", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categories", "k1", "(Ljava/util/List;)V", "Lcom/disney/wdpro/facilityui/viewmodels/g1$b;", "E0", "()Lcom/disney/wdpro/facilityui/viewmodels/g1$b;", "y0", "resume", "pause", "Lgp/c;", MMEConstants.CUSTOM_INFO_LOG, "T0", "(Lgp/c;)V", "Lcom/disney/wdpro/facilityui/event/g;", "a1", "(Lcom/disney/wdpro/facilityui/event/g;)V", "Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "c1", "(Lcom/disney/wdpro/facilityui/maps/provider/m$a;)V", "Lcom/disney/wdpro/facilityui/manager/p$a;", "S0", "(Lcom/disney/wdpro/facilityui/manager/p$a;)V", "ids", "v0", "Landroidx/lifecycle/r0;", "Lcom/google/common/collect/y0;", "Lcom/disney/wdpro/facility/model/Facility;", "F0", "()Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "", "l0", "()Landroidx/lifecycle/m0;", "", "k0", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "D0", "()Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "Lcom/disney/wdpro/support/filter/w;", "I0", "()Lcom/google/common/collect/y0;", "w0", "p1", "C0", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "s", "Lcom/google/common/collect/z0;", "Lcom/disney/wdpro/commons/utils/p;", "J0", "Lkotlin/Pair;", "m0", "Lcom/google/common/collect/a1;", "r0", "Lhp/a;", "d1", "Lcom/disney/wdpro/facilityui/event/e;", "r", "Lcom/disney/wdpro/facilityui/event/i;", "v1", "N0", "K0", "Lcom/disney/wdpro/commons/livedata/b;", "u0", "()Lcom/disney/wdpro/commons/livedata/b;", "Ljava/lang/Void;", "C", "u1", "Lcom/disney/wdpro/facilityui/fragments/finder/n;", "B0", "()Ljava/util/List;", "R0", "isOnProperty", "l1", "(Z)V", "Lcom/disney/wdpro/facilityui/viewmodels/e2;", "q1", "b1", "state", "Q0", "(I)V", "slideOffset", "P0", "(F)V", "Z0", "q0", "categoryListItem", "Y0", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)V", "withAnalytics", "i1", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Z)V", "u", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "selectedItem", "U0", "(Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;)V", "o1", "t1", "X0", "item", "index", "A", "(Lgp/x;I)V", "E", "M0", "L0", "onCleared", "x0", "z", "()Ljava/lang/Boolean;", "Landroid/content/Context;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/facilityui/manager/p;", "Ljava/util/List;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "G0", "()Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "setSelectedItem", com.disney.wdpro.facilityui.maps.d.ANCESTORS, "Lcom/google/common/collect/a1;", "nearbyFacilities", "selectedLocations", "Lcom/google/common/collect/y0;", "currentFilterState", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "deepLinkLocation", "deepLinkCategory", "deepLinkFilterNames", "deepLinkFilterIds", "isList", "Z", "m1", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "displayListLoaderRunnable", "Ljava/lang/Runnable;", "value", "A0", "Ljava/util/concurrent/Future;", "facilitiesFetchFuture", "Ljava/util/concurrent/Future;", "refreshFinder", "Landroidx/lifecycle/r0;", "triggerOnResume", "filterStateTrigger", "locateMeClicked", "bottomSheetState", "bottomSheetSlide", "Landroidx/lifecycle/p0;", "facilityList", "Landroidx/lifecycle/p0;", "facilityListForList", "showCategorySelector", "currentCategory", "guestOnProperty", "infoWindowSelected", "Lcom/disney/wdpro/commons/livedata/b;", "facilitySelected", "scrollToTop", "filterCountUpdate", "timeTravelNeeded", "showListLoader", "selectedFacilities", "groupedFacilities", "boundsData", "clusterData", "pinStackDialogData", "charactersEvent", "waitTimesAndScheduleData", "Landroidx/lifecycle/m0;", "Lgp/e0;", "waitTimesSchedulesAndFacilitiesSorter", "Landroidx/lifecycle/s0;", "waitTimesListener", "Landroidx/lifecycle/s0;", "charactersListener", "sharedPreferencesListener", "Lcom/disney/wdpro/facilityui/viewmodels/g1$b;", "waitTimesSource", "Lcom/disney/wdpro/commons/livedata/g;", "charactersSource", "Lcom/disney/wdpro/commons/livedata/g;", "isRegistered", "previousExpandedState", "I", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FinderViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,718:1\n1#2:719\n296#3,2:720\n1586#3:724\n1661#3,3:725\n777#3:728\n873#3,2:729\n37#4,2:722\n*S KotlinDebug\n*F\n+ 1 FinderViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FinderViewModel\n*L\n350#1:720,2\n504#1:724\n504#1:725,3\n218#1:728\n218#1:729,2\n424#1:722,2\n*E\n"})
public class g1 extends l0 {
    private static final long LOADER_DISPLAY_DELAY = 500;
    public static final double TAP_CLUSTER_DISTANCE = 1.0E-4d;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @Nullable
    private com.google.common.collect.a1<String, gp.x> ancestors;

    @NotNull
    private final androidx.lifecycle.r0<Float> bottomSheetSlide;

    @NotNull
    private final androidx.lifecycle.r0<Integer> bottomSheetState;

    @NotNull
    private final androidx.lifecycle.p0<Pair<List<gp.x>, Boolean>> boundsData;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private List<? extends CategoryListItem> categories;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.e> charactersEvent;

    @NotNull
    private final androidx.lifecycle.s0<com.disney.wdpro.facilityui.event.e> charactersListener;

    @Nullable
    private com.disney.wdpro.commons.livedata.g<com.disney.wdpro.facilityui.event.e> charactersSource;

    @NotNull
    private final androidx.lifecycle.r0<Pair<List<gp.x>, com.google.common.collect.a1<String, gp.x>>> clusterData;

    @NotNull
    private final Context context;

    @NotNull
    private final androidx.lifecycle.r0<CategoryListItem> currentCategory;

    @Nullable
    private FilterState currentFilterState;

    @Nullable
    private String deepLinkCategory;

    @Nullable
    private List<String> deepLinkFilterIds;

    @Nullable
    private List<String> deepLinkFilterNames;

    @Nullable
    private String deepLinkLocation;

    @NotNull
    private final Runnable displayListLoaderRunnable;

    @Nullable
    private Future<?> facilitiesFetchFuture;

    @NotNull
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;

    @NotNull
    private final androidx.lifecycle.r0<gp.q> facilityFilter;

    @NotNull
    private final androidx.lifecycle.p0<List<gp.x>> facilityList;

    @NotNull
    private final androidx.lifecycle.p0<List<gp.x>> facilityListForList;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.p facilityManager;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Pair<gp.x, gp.q>> facilitySelected;

    @NotNull
    private final androidx.lifecycle.r0<Integer> filterCountUpdate;

    @NotNull
    private final androidx.lifecycle.r0<FilterState> filterStateTrigger;

    @NotNull
    private final androidx.lifecycle.p0<com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x>> groupedFacilities;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> guestOnProperty;

    @NotNull
    private final Handler handler;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Pair<gp.x, gp.q>> infoWindowSelected;
    private boolean isList;
    private boolean isRegistered;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> locateMeClicked;

    @Nullable
    private List<gp.x> nearbyFacilities;

    @NotNull
    private final androidx.lifecycle.r0<PinStackDialogData> pinStackDialogData;
    private int previousExpandedState;

    @NotNull
    private final List<gp.b0> properties;

    @NotNull
    private final com.disney.wdpro.commons.monitor.v reachabilityMonitor;

    @NotNull
    private final androidx.lifecycle.r0<Unit> refreshFinder;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Void> scrollToTop;

    @NotNull
    private androidx.lifecycle.r0<com.google.common.collect.y0<Facility>> selectedFacilities;

    @Nullable
    private FinderClusterItem selectedItem;

    @Nullable
    private com.google.common.collect.y0<com.disney.wdpro.support.filter.w> selectedLocations;

    @Nullable
    private b sharedPreferencesListener;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showCategorySelector;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showListLoader;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Pair<List<gp.x>, com.google.common.collect.a1<String, gp.x>>> timeTravelNeeded;

    @NotNull
    private final com.disney.wdpro.facilityui.maps.provider.m travelTimeProvider;

    @NotNull
    private final androidx.lifecycle.r0<Unit> triggerOnResume;

    @NotNull
    private final androidx.lifecycle.m0<Pair<com.disney.wdpro.facilityui.event.i, com.disney.wdpro.facilityui.event.g>> waitTimesAndScheduleData;

    @NotNull
    private final androidx.lifecycle.s0<com.disney.wdpro.facilityui.event.i> waitTimesListener;

    @NotNull
    private final androidx.lifecycle.m0<gp.e0> waitTimesSchedulesAndFacilitiesSorter;

    @NotNull
    private final String waitTimesSortOrderRegex;

    @Nullable
    private androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> waitTimesSource;
    private static final String TAG = g1.class.getSimpleName();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/g1$b;", "Landroidx/lifecycle/r0;", "", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "key", "onSharedPreferenceChanged", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends androidx.lifecycle.r0<Unit> implements SharedPreferences.OnSharedPreferenceChangeListener {
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(@NotNull SharedPreferences sharedPreferences, @Nullable String key) {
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

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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
    public g1(@NotNull Context context, @NotNull StickyEventBus stickyEventBus, @NotNull com.disney.wdpro.facilityui.manager.p pVar, @NotNull List<gp.b0> list, @NotNull com.disney.wdpro.facilityui.fragments.y0 y0Var, @Named("WaitTimesSortingRegex") @NotNull String str, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.facilityui.maps.provider.m mVar, @NotNull com.disney.wdpro.commons.monitor.v vVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(pVar, "facilityManager");
        Intrinsics.checkNotNullParameter(list, "properties");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mVar, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.context = context;
        this.bus = stickyEventBus;
        this.facilityManager = pVar;
        this.properties = list;
        this.facilityConfig = y0Var;
        this.waitTimesSortOrderRegex = str;
        this.analyticsHelper = kVar;
        this.travelTimeProvider = mVar;
        this.reachabilityMonitor = vVar;
        this.handler = new Handler();
        this.displayListLoaderRunnable = new Runnable() { // from class: com.disney.wdpro.facilityui.viewmodels.m0
            @Override // java.lang.Runnable
            public final void run() {
                g1.t0(this.a);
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
        androidx.lifecycle.p0<List<gp.x>> p0Var = new androidx.lifecycle.p0<>();
        this.facilityList = p0Var;
        androidx.lifecycle.p0<List<gp.x>> p0Var2 = new androidx.lifecycle.p0<>();
        this.facilityListForList = p0Var2;
        this.showCategorySelector = new androidx.lifecycle.r0<>();
        this.currentCategory = new androidx.lifecycle.r0<>();
        androidx.lifecycle.r0<Boolean> r0Var4 = new androidx.lifecycle.r0<>();
        this.guestOnProperty = r0Var4;
        this.infoWindowSelected = new com.disney.wdpro.commons.livedata.b<>();
        this.facilitySelected = new com.disney.wdpro.commons.livedata.b<>();
        this.scrollToTop = new com.disney.wdpro.commons.livedata.b<>();
        androidx.lifecycle.r0<Integer> r0Var5 = new androidx.lifecycle.r0<>();
        this.filterCountUpdate = r0Var5;
        this.timeTravelNeeded = new com.disney.wdpro.commons.livedata.b<>();
        androidx.lifecycle.r0<Boolean> r0VarB = com.disney.wdpro.commons.livedata.k.b(p0Var2, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.d1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g1.s1(this.a, (List) obj));
            }
        });
        Intrinsics.checkNotNull(r0VarB, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        this.showListLoader = r0VarB;
        this.selectedFacilities = new androidx.lifecycle.r0<>();
        androidx.lifecycle.p0<com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x>> p0Var3 = new androidx.lifecycle.p0<>();
        this.groupedFacilities = p0Var3;
        androidx.lifecycle.p0<Pair<List<gp.x>, Boolean>> p0Var4 = new androidx.lifecycle.p0<>();
        this.boundsData = p0Var4;
        this.clusterData = new androidx.lifecycle.r0<>();
        this.pinStackDialogData = new androidx.lifecycle.r0<>();
        this.charactersEvent = new androidx.lifecycle.p0<>();
        androidx.lifecycle.r0<gp.q> r0Var6 = new androidx.lifecycle.r0<>();
        this.facilityFilter = r0Var6;
        androidx.lifecycle.m0<Pair<com.disney.wdpro.facilityui.event.i, com.disney.wdpro.facilityui.event.g>> m0VarC = com.disney.wdpro.commons.livedata.j.INSTANCE.c(CollectionsKt.listOf(new androidx.lifecycle.r0[]{y(), x()}), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.e1
            public final Object invoke(Object obj) {
                return g1.w1((List) obj);
            }
        });
        this.waitTimesAndScheduleData = m0VarC;
        androidx.lifecycle.m0<gp.e0> m0VarB = com.disney.wdpro.commons.livedata.k.b(m0VarC, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.f1
            public final Object invoke(Object obj) {
                return g1.y1(this.a, (Pair) obj);
            }
        });
        this.waitTimesSchedulesAndFacilitiesSorter = m0VarB;
        this.waitTimesListener = new androidx.lifecycle.s0() { // from class: com.disney.wdpro.facilityui.viewmodels.n0
            public final void onChanged(Object obj) {
                g1.x1(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        };
        this.charactersListener = new androidx.lifecycle.s0() { // from class: com.disney.wdpro.facilityui.viewmodels.o0
            public final void onChanged(Object obj) {
                g1.o0(this.a, (com.disney.wdpro.facilityui.event.e) obj);
            }
        };
        r0Var3.setValue(5);
        r0Var4.setValue(Boolean.FALSE);
        r0Var5.setValue(0);
        p0Var.addSource(m0VarB, new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.p0
            public final Object invoke(Object obj) {
                return g1.b0(this.a, (gp.e0) obj);
            }
        }));
        p0Var4.addSource(p0Var, new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.q0
            public final Object invoke(Object obj) {
                return g1.c0(this.a, (List) obj);
            }
        }));
        p0Var3.addSource(p0Var4, new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.r0
            public final Object invoke(Object obj) {
                return g1.d0(this.a, (Pair) obj);
            }
        }));
        p0Var2.addSource(androidx.lifecycle.q1.i(r0Var2, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.s0
            public final Object invoke(Object obj) {
                return g1.e0(this.a, (Unit) obj);
            }
        }), new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.x0
            public final Object invoke(Object obj) {
                return g1.f0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        p0Var2.addSource(androidx.lifecycle.q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.y0
            public final Object invoke(Object obj) {
                return g1.g0(this.a, (Unit) obj);
            }
        }), new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.z0
            public final Object invoke(Object obj) {
                return g1.h0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        p0Var2.addSource(androidx.lifecycle.q1.i(r0Var6, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.a1
            public final Object invoke(Object obj) {
                return g1.i0(this.a, (gp.q) obj);
            }
        }), new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.b1
            public final Object invoke(Object obj) {
                return g1.j0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        b bVarE0 = E0();
        if (bVarE0 != null) {
            this.sharedPreferencesListener = bVarE0;
            com.disney.wdpro.commons.utils.x.k(context).registerOnSharedPreferenceChangeListener(this.sharedPreferencesListener);
            b bVar = this.sharedPreferencesListener;
            Intrinsics.checkNotNull(bVar);
            p0Var2.addSource(bVar, new c(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.c1
                public final Object invoke(Object obj) {
                    return g1.Q(this.a, (Unit) obj);
                }
            }));
        }
        this.previousExpandedState = 4;
    }

    private final boolean O0() {
        Integer num = (Integer) this.bottomSheetState.getValue();
        return num == null || num.intValue() != 5;
    }

    public static Unit Q(g1 g1Var, Unit unit) {
        androidx.lifecycle.r0<Unit> r0Var = g1Var.refreshFinder;
        Unit unit2 = Unit.INSTANCE;
        r0Var.setValue(unit2);
        return unit2;
    }

    public static com.disney.wdpro.commons.utils.p T(gp.x xVar) {
        if (xVar != null) {
            return new com.disney.wdpro.commons.utils.p(xVar.getLatitude(), xVar.getLongitude());
        }
        return null;
    }

    public static com.disney.wdpro.commons.utils.p V(Function1 function1, Object obj) {
        return (com.disney.wdpro.commons.utils.p) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V0(FinderClusterItem finderClusterItem, List list, gp.x xVar) {
        return xVar != null && Math.abs(finderClusterItem.c().getLatitude() - xVar.getLatitude()) <= 1.0E-4d && Math.abs(finderClusterItem.c().getLongitude() - xVar.getLongitude()) <= 1.0E-4d && !list.contains(xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(g1 g1Var, gp.e0 e0Var) {
        List<? extends gp.x> list;
        if (e0Var != null && (list = (List) g1Var.facilityList.getValue()) != null) {
            List<gp.x> listSort = e0Var.sort(list);
            g1Var.facilityList.setValue(listSort);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSort) {
                if (((gp.x) obj).getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
                    arrayList.add(obj);
                }
            }
            g1Var.facilityListForList.setValue(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(g1 g1Var, List list) {
        List<gp.x> listD = com.disney.wdpro.facilityui.adapters.d.d(list);
        if (listD != null) {
            Pair pair = (Pair) g1Var.boundsData.getValue();
            if (Intrinsics.areEqual(listD, pair != null ? (List) pair.getFirst() : null)) {
                return Unit.INSTANCE;
            }
        }
        g1Var.nearbyFacilities = new ArrayList();
        g1Var.ancestors = com.disney.wdpro.facilityui.adapters.d.h(list);
        g1Var.boundsData.setValue(new Pair(listD, Boolean.valueOf(g1Var.n1())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(g1 g1Var, Pair pair) {
        androidx.lifecycle.p0<com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x>> p0Var = g1Var.groupedFacilities;
        Intrinsics.checkNotNull(pair);
        Iterable iterable = (Iterable) pair.getFirst();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.t0
            public final Object invoke(Object obj) {
                return g1.T((gp.x) obj);
            }
        };
        p0Var.setValue(com.google.common.collect.w1.b(iterable, new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.viewmodels.u0
            public final Object apply(Object obj) {
                return g1.V(function1, obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 e0(g1 g1Var, Unit unit) {
        return new com.disney.wdpro.commons.livedata.a(g1Var.facilityManager.z());
    }

    private final void e1() {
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
            s0(name);
            String str = this.deepLinkLocation;
            if (str == null && this.deepLinkFilterNames == null && this.deepLinkFilterIds == null) {
                this.refreshFinder.setValue(Unit.INSTANCE);
                return;
            }
            com.disney.wdpro.facilityui.manager.p pVar = this.facilityManager;
            List<String> listListOf = CollectionsKt.listOf(str);
            List<String> listEmptyList = this.deepLinkFilterNames;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<String> listEmptyList2 = this.deepLinkFilterIds;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            pVar.B(listListOf, listEmptyList, listEmptyList2);
            this.deepLinkLocation = null;
            this.deepLinkFilterNames = null;
            this.deepLinkFilterIds = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(g1 g1Var, com.disney.wdpro.commons.t tVar) {
        if (tVar != null && tVar.isSuccess()) {
            Object payload = tVar.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            List<? extends CategoryListItem> list = (List) payload;
            g1Var.categories = list;
            if (g1Var.deepLinkCategory != null && !list.isEmpty()) {
                g1Var.e1();
            }
            g1Var.k1(g1Var.categories);
        }
        return Unit.INSTANCE;
    }

    private final void f1(gp.q facilityFilter) {
        com.disney.wdpro.commons.livedata.g<com.disney.wdpro.facilityui.event.e> gVar = this.charactersSource;
        if (gVar != null) {
            this.charactersEvent.removeSource(gVar);
        }
        gp.q qVarH = new gp.q.a(facilityFilter).k(gp.e.CHARACTERS).h();
        com.disney.wdpro.facilityui.util.f fVarI = this.facilityManager.i(qVarH, this.properties, qVarH.getFacilityType());
        Intrinsics.checkNotNullExpressionValue(fVarI, "lookupCharacters(...)");
        com.disney.wdpro.commons.livedata.g<com.disney.wdpro.facilityui.event.e> gVarE = com.disney.wdpro.commons.livedata.k.e(fVarI, false, 1, (Object) null);
        this.charactersSource = gVarE;
        if (gVarE != null) {
            this.charactersEvent.addSource(gVarE, this.charactersListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 g0(g1 g1Var, Unit unit) {
        CategoryListItem categoryListItem = (CategoryListItem) g1Var.currentCategory.getValue();
        if (categoryListItem != null) {
            return new com.disney.wdpro.commons.livedata.a(g1Var.facilityManager.k(categoryListItem));
        }
        return null;
    }

    private final void g1() {
        if (this.waitTimesSource == null) {
            com.disney.wdpro.facilityui.util.p0 p0VarL = this.facilityManager.l();
            this.waitTimesSource = p0VarL;
            if (p0VarL != null) {
                y().addSource(p0VarL, this.waitTimesListener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(g1 g1Var, com.disney.wdpro.commons.t tVar) {
        gp.q facilityFilter;
        if (tVar != null && tVar.isSuccess()) {
            FilterState filterState = (FilterState) tVar.getPayload();
            g1Var.currentFilterState = filterState;
            g1Var.selectedLocations = filterState != null ? filterState.e() : null;
            FilterState filterState2 = g1Var.currentFilterState;
            if (filterState2 != null && (facilityFilter = filterState2.getFacilityFilter()) != null) {
                g1Var.filterCountUpdate.setValue(Integer.valueOf(facilityFilter.i()));
                androidx.lifecycle.r0<gp.q> r0Var = g1Var.facilityFilter;
                if (!g1Var.y0()) {
                    facilityFilter = new gp.q.a().h();
                }
                r0Var.setValue(facilityFilter);
            }
        }
        return Unit.INSTANCE;
    }

    private final void h1(gp.x finderItem) {
        String strK;
        List listSplit$default;
        if (finderItem.getBuildingFacilityType().getType() == gp.w.a.DINING) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "Finder");
            linkedHashMap.put(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, finderItem.getName());
            String id = finderItem.getId();
            String str = (id == null || (listSplit$default = StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0);
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put(OlciAnalyticsUtils.ONE_SOURCE_ID_KEY, str);
            linkedHashMap.put("view.type", "List");
            com.disney.wdpro.facilityui.event.i iVar = (com.disney.wdpro.facilityui.event.i) F().getValue();
            if (iVar != null && (strK = iVar.k(finderItem)) != null) {
                str2 = strK;
            }
            linkedHashMap.put("search.window", str2);
            this.analyticsHelper.b("Choose_DINING", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 i0(g1 g1Var, gp.q qVar) {
        com.google.common.util.concurrent.p pVarS;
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
            g1Var.f1(qVar);
            pVarS = com.google.common.util.concurrent.i.e(g1Var.charactersSource);
        } else {
            pVarS = g1Var.facilityManager.s(categoryListItem, qVar);
        }
        g1Var.facilitiesFetchFuture = pVarS;
        return new com.disney.wdpro.commons.livedata.a(pVarS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(g1 g1Var, com.disney.wdpro.commons.t tVar) {
        com.disney.wdpro.commons.livedata.g<com.disney.wdpro.facilityui.event.e> gVar;
        if (tVar != null) {
            if (tVar.isSuccess()) {
                CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.CHARACTERS;
                CategoryListItem categoryListItem = (CategoryListItem) g1Var.currentCategory.getValue();
                if (clientPopulated != (categoryListItem != null ? categoryListItem.getClientPopulated() : null) && (gVar = g1Var.charactersSource) != null) {
                    gVar.d(true);
                }
                g1Var.handler.removeCallbacks(g1Var.displayListLoaderRunnable);
                if (!(tVar.getPayload() instanceof com.disney.wdpro.commons.livedata.g)) {
                    Object payload = tVar.getPayload();
                    Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.CategoryFacilities");
                    g1Var.T0((CategoryFacilities) payload);
                }
            } else if (!(tVar.getThrowable() instanceof CancellationException)) {
                g1Var.facilityList.setValue(CollectionsKt.emptyList());
                g1Var.facilityListForList.setValue(CollectionsKt.emptyList());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void j1(g1 g1Var, CategoryListItem categoryListItem, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCategory");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        g1Var.i1(categoryListItem, z);
    }

    private final void n0() {
        z0("Filter_Category");
    }

    private final boolean n1() {
        com.google.common.collect.y0<com.disney.wdpro.support.filter.w> y0Var = this.selectedLocations;
        return y0Var != null && y0Var.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(g1 g1Var, com.disney.wdpro.facilityui.event.e eVar) {
        List listEmptyList;
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(eVar, MMEConstants.CUSTOM_INFO_LOG);
        g1Var.facilityManager.o(TAG, Facility.FacilityDataType.THEME_PARK);
        androidx.lifecycle.p0<List<gp.x>> p0Var = g1Var.facilityList;
        com.google.common.collect.o<String, gp.x> oVarF = eVar.f();
        if (oVarF == null || (collectionValues = oVarF.values()) == null || (listEmptyList = CollectionsKt.toList(collectionValues)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        p0Var.setValue(listEmptyList);
        g1Var.handler.removeCallbacks(g1Var.displayListLoaderRunnable);
        g1Var.showListLoader.setValue(Boolean.FALSE);
        g1Var.charactersEvent.setValue(eVar);
    }

    private final void p0() {
        y().setValue((Object) null);
        this.handler.removeCallbacks(this.displayListLoaderRunnable);
    }

    private final void r1() {
        z0(!O0() ? "Show_List_View" : "MapView");
    }

    private final void s0(String facilityName) {
        HashMap map = new HashMap();
        map.put("entity.type", facilityName);
        map.put("view.type", qo.f.INSTANCE.b(O0()));
        this.analyticsHelper.d("content/finder", getClass().getSimpleName(), map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s1(g1 g1Var, List list) {
        g1Var.handler.removeCallbacks(g1Var.displayListLoaderRunnable);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(g1 g1Var) {
        g1Var.showListLoader.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair w1(List list) {
        Intrinsics.checkNotNullParameter(list, "results");
        Object obj = list.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.WaitTimesEvent");
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.event.SchedulesEvent");
        return new Pair((com.disney.wdpro.facilityui.event.i) obj, (com.disney.wdpro.facilityui.event.g) obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(g1 g1Var, com.disney.wdpro.facilityui.event.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, MMEConstants.CUSTOM_INFO_LOG);
        g1Var.y().setValue(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gp.e0 y1(g1 g1Var, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "waitTimesAndSchedules");
        CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.WAIT_TIMES;
        CategoryListItem categoryListItem = (CategoryListItem) g1Var.currentCategory.getValue();
        if (clientPopulated == (categoryListItem != null ? categoryListItem.getClientPopulated() : null)) {
            return new gp.e0(g1Var.waitTimesSortOrderRegex, (com.disney.wdpro.facilityui.event.i) pair.getFirst(), (com.disney.wdpro.facilityui.event.g) pair.getSecond());
        }
        return null;
    }

    private final void z0(String trackAction) {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        qo.f.Companion companion = qo.f.INSTANCE;
        Map.Entry<String, String> entryA = companion.a();
        Map.Entry entryM = com.google.common.collect.t1.m("view.type", companion.b(O0()));
        CategoryListItem categoryListItemC0 = C0();
        kVar.e(trackAction, new Map.Entry[]{entryA, entryM, com.google.common.collect.t1.m("entity.type", categoryListItemC0 != null ? categoryListItemC0.getName() : null)});
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    public void A(@NotNull gp.x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        com.disney.wdpro.commons.livedata.b<Pair<gp.x, gp.q>> bVar = this.facilitySelected;
        Object value = this.facilityFilter.getValue();
        Intrinsics.checkNotNull(value);
        bVar.setValue(new Pair(item, value));
        h1(item);
    }

    @NotNull
    public final List<CategoryListItem> A0() {
        return this.categories;
    }

    @NotNull
    public final List<FacilityTypeUIModel> B0() {
        List<? extends CategoryListItem> list = this.categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new FacilityTypeUIModel((CategoryListItem) it.next()));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<Void> C() {
        return this.scrollToTop;
    }

    @Nullable
    public CategoryListItem C0() {
        return (CategoryListItem) this.currentCategory.getValue();
    }

    @Nullable
    /* JADX INFO: renamed from: D0, reason: from getter */
    public final FilterState getCurrentFilterState() {
        return this.currentFilterState;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<Boolean> E() {
        return this.showListLoader;
    }

    @Nullable
    public b E0() {
        return new b();
    }

    @NotNull
    public final androidx.lifecycle.r0<com.google.common.collect.y0<Facility>> F0() {
        return this.selectedFacilities;
    }

    @Nullable
    /* JADX INFO: renamed from: G0, reason: from getter */
    public final FinderClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    @Nullable
    public final com.google.common.collect.y0<com.disney.wdpro.support.filter.w> I0() {
        return this.selectedLocations;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x>> J0() {
        return this.groupedFacilities;
    }

    @NotNull
    public final androidx.lifecycle.m0<Pair<gp.x, gp.q>> K0() {
        return this.infoWindowSelected;
    }

    public final boolean L0() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    public final boolean M0() {
        com.google.common.collect.u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1VarD;
        FilterState currentFilterState = getCurrentFilterState();
        return ((currentFilterState == null || (u1VarD = currentFilterState.d()) == null) ? 0 : u1VarD.size()) > 0;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> N0() {
        return this.guestOnProperty;
    }

    public final void P0(float slideOffset) {
        this.bottomSheetSlide.setValue(Float.valueOf(slideOffset));
    }

    public final void Q0(int state) {
        if (state == 3 || state == 4 || state == 5) {
            this.bottomSheetState.setValue(Integer.valueOf(state));
        }
    }

    public final void R0() {
        this.triggerOnResume.setValue(Unit.INSTANCE);
        this.showCategorySelector.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void S0(@NotNull com.disney.wdpro.facilityui.manager.p.a event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        this.selectedFacilities.setValue(com.google.common.collect.y0.s((Collection) event.getPayload()));
    }

    public final void T0(@NotNull CategoryFacilities event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        List<Facility.FacilityDataType> listD = event.d();
        g1();
        com.disney.wdpro.facilityui.manager.p pVar = this.facilityManager;
        String str = TAG;
        Facility.FacilityDataType[] facilityDataTypeArr = (Facility.FacilityDataType[]) listD.toArray(new Facility.FacilityDataType[0]);
        pVar.o(str, (Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
        this.facilityList.setValue(event.c());
        this.facilityListForList.setValue(event.b());
    }

    public final void U0(@Nullable final FinderClusterItem selectedItem) {
        this.selectedItem = selectedItem;
        if (selectedItem == null) {
            this.clusterData.setValue((Object) null);
            List<gp.x> list = this.nearbyFacilities;
            if (list != null) {
                list.clear();
                return;
            }
            return;
        }
        final List<gp.x> list2 = this.nearbyFacilities;
        if (list2 != null) {
            list2.clear();
            List<gp.x> listM1 = selectedItem.m1();
            Intrinsics.checkNotNullExpressionValue(listM1, "getFacilities(...)");
            list2.addAll(listM1);
            com.google.common.collect.z0 z0Var = (com.google.common.collect.z0) this.groupedFacilities.getValue();
            if (z0Var != null) {
                com.google.common.collect.g0 g0VarQ = com.google.common.collect.g0.q(z0Var.C());
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.v0
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(g1.V0(selectedItem, list2, (gp.x) obj));
                    }
                };
                g0VarQ.k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.viewmodels.w0
                    public final boolean apply(Object obj) {
                        return g1.W0(function1, obj);
                    }
                }).j(list2);
                if (list2.size() == 1 && (list2.get(0) instanceof gp.v)) {
                    gp.x xVar = list2.get(0);
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
                    gp.v vVar = (gp.v) xVar;
                    vVar.m(null);
                    this.travelTimeProvider.a(vVar);
                }
            }
        }
        this.clusterData.setValue(new Pair(this.nearbyFacilities, this.ancestors));
    }

    public final void X0() {
        FinderClusterItem finderClusterItem = this.selectedItem;
        if (finderClusterItem != null) {
            com.disney.wdpro.commons.livedata.b<Pair<gp.x, gp.q>> bVar = this.infoWindowSelected;
            gp.x facility = finderClusterItem.getFacility();
            Object value = this.facilityFilter.getValue();
            Intrinsics.checkNotNull(value);
            bVar.setValue(new Pair(facility, value));
        }
    }

    public final void Y0(@NotNull CategoryListItem categoryListItem) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        this.triggerOnResume.setValue(Unit.INSTANCE);
        j1(this, categoryListItem, false, 2, null);
        n0();
        this.showCategorySelector.setValue(Boolean.FALSE);
    }

    public final void Z0() {
        q0();
    }

    @Subscribe
    public void a1(@NotNull com.disney.wdpro.facilityui.event.g event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (TextUtils.equals(event.a(), TAG)) {
            x().setValue(event);
        }
    }

    public final void b1() {
        r1();
        Integer num = (Integer) this.bottomSheetState.getValue();
        if (num == null || num.intValue() != 5) {
            q0();
        } else {
            this.scrollToTop.call();
            this.bottomSheetState.setValue(4);
        }
    }

    @Subscribe
    public final void c1(@NotNull com.disney.wdpro.facilityui.maps.provider.m.a event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        List<gp.x> list = this.nearbyFacilities;
        if (list != null && event.b() && list.size() == 1 && (list.get(0) instanceof gp.v)) {
            gp.x xVar = list.get(0);
            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
            ((gp.v) xVar).m(event.getTravelTimeInMinutes());
            this.timeTravelNeeded.setValue(new Pair(list, this.ancestors));
        }
    }

    @NotNull
    public final androidx.lifecycle.m0<PinStackDialogData> d1() {
        return this.pinStackDialogData;
    }

    public final void i1(@NotNull CategoryListItem categoryListItem, boolean withAnalytics) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        this.currentCategory.setValue(categoryListItem);
        this.refreshFinder.setValue(Unit.INSTANCE);
        if (withAnalytics) {
            String name = categoryListItem.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            s0(name);
        }
    }

    @NotNull
    public final androidx.lifecycle.m0<Float> k0() {
        return this.bottomSheetSlide;
    }

    public void k1(@NotNull List<? extends CategoryListItem> categories) {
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
        j1(this, categoryListItem, false, 2, null);
    }

    @NotNull
    public final androidx.lifecycle.m0<Integer> l0() {
        return this.bottomSheetState;
    }

    public final void l1(boolean isOnProperty) {
        this.guestOnProperty.setValue(Boolean.valueOf(isOnProperty));
    }

    @NotNull
    public final androidx.lifecycle.m0<Pair<List<gp.x>, Boolean>> m0() {
        return this.boundsData;
    }

    public final void m1(boolean z) {
        this.isList = z;
    }

    public final boolean o1() {
        FinderClusterItem finderClusterItem;
        List<gp.x> list = this.nearbyFacilities;
        return list != null && (((finderClusterItem = this.selectedItem) != null && finderClusterItem.a()) || list.size() > 1);
    }

    protected void onCleared() {
        p0();
        super.onCleared();
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> p1() {
        return this.showCategorySelector;
    }

    public final void pause() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
    }

    public final void q0() {
        Object value = this.bottomSheetState.getValue();
        Intrinsics.checkNotNull(value);
        this.previousExpandedState = ((Number) value).intValue();
        this.bottomSheetState.setValue(5);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.livedata.b<ListError> D() {
        return new com.disney.wdpro.commons.livedata.b<>();
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.e> r() {
        return this.charactersEvent;
    }

    @NotNull
    public final androidx.lifecycle.m0<Pair<List<gp.x>, com.google.common.collect.a1<String, gp.x>>> r0() {
        return this.clusterData;
    }

    public final void resume() {
        if (!this.isRegistered) {
            this.bus.register(this);
            this.isRegistered = true;
        }
        this.triggerOnResume.setValue(Unit.INSTANCE);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<CategoryListItem> s() {
        return this.currentCategory;
    }

    public final void t1() {
        androidx.lifecycle.r0<PinStackDialogData> r0Var = this.pinStackDialogData;
        List<gp.x> list = this.nearbyFacilities;
        com.disney.wdpro.facilityui.event.i iVar = (com.disney.wdpro.facilityui.event.i) y().getValue();
        com.disney.wdpro.facilityui.event.g gVar = (com.disney.wdpro.facilityui.event.g) x().getValue();
        com.google.common.collect.a1<String, gp.x> a1Var = this.ancestors;
        Object value = this.facilityFilter.getValue();
        Intrinsics.checkNotNull(value);
        r0Var.setValue(new PinStackDialogData(list, iVar, gVar, a1Var, (gp.q) value));
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public androidx.lifecycle.m0<List<gp.x>> u() {
        return this.facilityListForList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.livedata.b<Pair<gp.x, gp.q>> t() {
        return this.facilitySelected;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<Pair<List<gp.x>, com.google.common.collect.a1<String, gp.x>>> u1() {
        return this.timeTravelNeeded;
    }

    public final void v0(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.facilityManager.f(ids);
    }

    @NotNull
    public final androidx.lifecycle.m0<Pair<com.disney.wdpro.facilityui.event.i, com.disney.wdpro.facilityui.event.g>> v1() {
        return this.waitTimesAndScheduleData;
    }

    @NotNull
    public final androidx.lifecycle.m0<Integer> w0() {
        return this.filterCountUpdate;
    }

    public final void x0() {
        z0("Filter");
    }

    public boolean y0() {
        return true;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @Nullable
    public Boolean z() {
        Integer num = (Integer) this.bottomSheetState.getValue();
        return Boolean.valueOf(num != null && num.intValue() == 3);
    }
}

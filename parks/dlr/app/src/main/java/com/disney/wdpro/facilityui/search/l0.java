package com.disney.wdpro.facilityui.search;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioRecordingConfiguration;
import android.text.TextUtils;
import androidx.lifecycle.q1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.dto.SearchSuggestionData;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItemType;
import com.disney.wdpro.facility.model.SearchSuggestion;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.viewmodels.ListError;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.actions.SearchIntents;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uo.SAYTCell;
import uo.SuggestedSearchCellModel;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00ad\u00012\u00020\u0001:\u0002®\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000¢\u0006\u0004\b,\u0010\"J\u0017\u0010/\u001a\u00020 2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020 ¢\u0006\u0004\b1\u0010*J\u0017\u00104\u001a\u00020 2\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020 H\u0000¢\u0006\u0004\b6\u0010*J\u000f\u00107\u001a\u00020 H\u0000¢\u0006\u0004\b7\u0010*J\u001f\u0010;\u001a\u00020 2\u0006\u00108\u001a\u00020$2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020 ¢\u0006\u0004\b=\u0010*J\r\u0010>\u001a\u00020 ¢\u0006\u0004\b>\u0010*J\u0015\u0010@\u001a\u00020 2\u0006\u0010?\u001a\u00020\u001c¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020 ¢\u0006\u0004\bB\u0010*J\u001d\u0010F\u001a\u00020 2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u000209¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020 2\u0006\u0010H\u001a\u000209¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020 2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010#H\u0000¢\u0006\u0004\bM\u0010'J\u0017\u0010O\u001a\u00020 2\u0006\u0010.\u001a\u00020NH\u0007¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001c0QH\u0000¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001c0QH\u0000¢\u0006\u0004\bT\u0010SJ\u0015\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001c0QH\u0000¢\u0006\u0004\bU\u0010SJ\u0015\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001a0QH\u0000¢\u0006\u0004\bV\u0010SJ\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001c0QH\u0000¢\u0006\u0004\bW\u0010SJ\u0015\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001c0QH\u0000¢\u0006\u0004\bX\u0010SJ\u001b\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0#0YH\u0000¢\u0006\u0004\b[\u0010\\J\u0015\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001c0QH\u0000¢\u0006\u0004\b]\u0010SJ\u0015\u0010_\u001a\b\u0012\u0004\u0012\u00020^0QH\u0016¢\u0006\u0004\b_\u0010SJ\u001b\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0QH\u0016¢\u0006\u0004\b`\u0010SJ!\u0010d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020c0b0aH\u0016¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\b\u0012\u0004\u0012\u00020f0QH\u0016¢\u0006\u0004\bg\u0010SJ\u0015\u0010i\u001a\b\u0012\u0004\u0012\u00020h0aH\u0016¢\u0006\u0004\bi\u0010eJ\u0017\u0010j\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010YH\u0016¢\u0006\u0004\bj\u0010\\J\u0011\u0010k\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bn\u0010oJ\u0019\u0010q\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030p0aH\u0000¢\u0006\u0004\bq\u0010eJ%\u0010t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z0rj\b\u0012\u0004\u0012\u00020Z`s0YH\u0000¢\u0006\u0004\bt\u0010\\R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010x\u001a\u0004\by\u0010zR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010{\u001a\u0004\b|\u0010}R\u0018\u0010\t\u001a\u00020\b8\u0006¢\u0006\r\n\u0004\b\t\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0084\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0085\u0001R\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0086\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0087\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0088\u0001R\u0015\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0088\u0001R\u001d\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008a\u0001R\u001d\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u001d\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008a\u0001R\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0Q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u008a\u0001R\u001d\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R#\u0010\u008f\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008a\u0001R\u001d\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008a\u0001R\u001d\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020f0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008a\u0001R\u001d\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020h0a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R#\u0010\u0094\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0#0Y8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u0096\u0001\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030p0a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0093\u0001R/\u0010\u0097\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020Z0rj\b\u0012\u0004\u0012\u00020Z`s0Y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u001e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001d\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020f0a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0093\u0001R)\u0010\u009c\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020c0b0a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0093\u0001R\u001f\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020^0Q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u008a\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010 \u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009f\u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¤\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u00107R)\u0010§\u0001\u001a\u0012\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¦\u00010\u0010\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010©\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u00107R\u0018\u0010ª\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u00107R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010\u009f\u0001R\u0018\u0010¬\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u00107¨\u0006¯\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/search/l0;", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "Landroid/content/Context;", "context", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/facilityui/fragments/y0;", "config", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "Lyn/d0;", "searchSuggestionsRepository", "Lcom/disney/wdpro/facilityui/search/h;", "searchScreenAnalytics", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "", "Lro/w;", "facilityTypes", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lkotlinx/coroutines/l0;", "dispatcher", "ioDispatcher", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/fragments/y0;Lcom/disney/wdpro/facilityui/manager/n;Lyn/d0;Lcom/disney/wdpro/facilityui/search/h;Lcom/disney/wdpro/commons/monitor/v;Ljava/util/List;Lcom/disney/wdpro/commons/utils/a;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "", "searchText", "", "i0", "(Ljava/lang/String;)Z", SearchIntents.EXTRA_QUERY, "", "d0", "(Ljava/lang/String;)V", "", "Lro/x;", "finderItems", "s0", "(Ljava/util/List;)V", "r0", "m0", "()V", "c0", "x0", "Lcom/disney/wdpro/facilityui/manager/n$c;", "event", "o0", "(Lcom/disney/wdpro/facilityui/manager/n$c;)V", "l0", "", "text", "B0", "(Ljava/lang/CharSequence;)V", "a0", "Z", "item", "", "index", "A", "(Lro/x;I)V", "resume", "pause", "calledFromTouchEvent", "j0", "(Z)V", "w0", "Luo/c;", "suggestedSearch", "position", "z0", "(Luo/c;I)V", "screenVariantValue", "y0", "(I)V", "Landroid/media/AudioRecordingConfiguration;", "configs", "q0", "Lcom/disney/wdpro/facilityui/event/g;", "p0", "(Lcom/disney/wdpro/facilityui/event/g;)V", "Landroidx/lifecycle/r0;", "E0", "()Landroidx/lifecycle/r0;", "H0", "F0", "A0", "k0", "C0", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/commons/adapter/g;", "J0", "()Landroidx/lifecycle/m0;", "G0", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "b0", "g0", "Lcom/disney/wdpro/commons/livedata/b;", "Lkotlin/Pair;", "Lro/q;", "e0", "()Lcom/disney/wdpro/commons/livedata/b;", "Ljava/lang/Void;", "v0", "Lcom/disney/wdpro/facilityui/viewmodels/e2;", "D0", "E", "z", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/facilityui/util/s;", "v", "()Lcom/disney/wdpro/facilityui/util/s;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "n0", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "u0", "Landroid/content/Context;", "f0", "()Landroid/content/Context;", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "getConfig", "()Lcom/disney/wdpro/facilityui/fragments/y0;", "Lcom/disney/wdpro/facilityui/manager/n;", "h0", "()Lcom/disney/wdpro/facilityui/manager/n;", "Lyn/d0;", "getSearchSuggestionsRepository", "()Lyn/d0;", "Lcom/disney/wdpro/facilityui/search/h;", "Lcom/disney/wdpro/commons/monitor/v;", "Ljava/util/List;", "Lcom/disney/wdpro/commons/utils/a;", "Lkotlinx/coroutines/l0;", "showSearchIcon", "Landroidx/lifecycle/r0;", "showXIcon", "showLoadingIcon", "showSearchResults", "hideKeyboardToggle", "facilitiesFound", "showCancelButton", "scrollToTop", "showOffline", "Lcom/disney/wdpro/commons/livedata/b;", "suggestions", "Landroidx/lifecycle/m0;", "navigate", "saytResults", "Landroidx/lifecycle/p0;", "searchTextUpdate", "Landroidx/lifecycle/p0;", "requestSuggestions", "facilitySelected", "category", "lastQuery", "Ljava/lang/String;", "lastSearchType", "Ljava/util/concurrent/atomic/AtomicBoolean;", "searching", "Ljava/util/concurrent/atomic/AtomicBoolean;", "recordingText", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/facility/model/SAYTItem;", "currentSearchFuture", "Ljava/util/concurrent/Future;", "enableSAYTUpdates", "suggestedSearchExecuting", "searchId", "isRegistered", "Companion", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchScreenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreenViewModel.kt\ncom/disney/wdpro/facilityui/search/SearchScreenViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,586:1\n1#2:587\n1586#3:588\n1661#3,3:589\n812#3,12:592\n777#3:604\n873#3,2:605\n777#3:607\n873#3,2:608\n1586#3:610\n1661#3,3:611\n812#3,12:614\n777#3:626\n873#3,2:627\n777#3:629\n873#3,2:630\n1586#3:632\n1661#3,3:633\n777#3:636\n873#3,2:637\n1586#3:639\n1661#3,3:640\n1849#3,2:643\n1851#3:646\n777#3:647\n873#3,2:648\n1586#3:650\n1661#3,3:651\n18#4:645\n*S KotlinDebug\n*F\n+ 1 SearchScreenViewModel.kt\ncom/disney/wdpro/facilityui/search/SearchScreenViewModel\n*L\n372#1:588\n372#1:589,3\n377#1:592,12\n378#1:604\n378#1:605,2\n379#1:607\n379#1:608,2\n380#1:610\n380#1:611,3\n387#1:614,12\n388#1:626\n388#1:627,2\n389#1:629\n389#1:630,2\n390#1:632\n390#1:633,3\n531#1:636\n531#1:637,2\n532#1:639\n532#1:640,3\n534#1:643,2\n534#1:646\n157#1:647\n157#1:648,2\n159#1:650\n159#1:651,3\n535#1:645\n*E\n"})
public final class l0 extends com.disney.wdpro.facilityui.viewmodels.l0 {
    private static final int MINIMUM_CHARACTERS_FOR_SAYT = 3;

    @NotNull
    private static final String SEARCH_TYPE_DEFAULT = "Default";

    @NotNull
    private static final String SEARCH_TYPE_RECENT = "Recent";

    @NotNull
    private static final String SEARCH_TYPE_SUGGESTED = "Suggested";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private androidx.lifecycle.r0<CategoryListItem> category;

    @NotNull
    private final y0 config;

    @NotNull
    private final Context context;

    @Nullable
    private Future<List<SAYTItem>> currentSearchFuture;

    @NotNull
    private final kotlinx.coroutines.l0 dispatcher;
    private boolean enableSAYTUpdates;

    @NotNull
    private final androidx.lifecycle.r0<List<ro.x>> facilitiesFound;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityManager;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Pair<ro.x, ro.q>> facilitySelected;

    @NotNull
    private final List<ro.w> facilityTypes;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> hideKeyboardToggle;

    @NotNull
    private final kotlinx.coroutines.l0 ioDispatcher;
    private boolean isRegistered;

    @Nullable
    private String lastQuery;

    @NotNull
    private String lastSearchType;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<NavigationEntry<?>> navigate;

    @NotNull
    private final com.disney.wdpro.commons.monitor.v reachabilityMonitor;
    private boolean recordingText;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Void> requestSuggestions;

    @NotNull
    private androidx.lifecycle.m0<ArrayList<com.disney.wdpro.commons.adapter.g>> saytResults;

    @NotNull
    private final androidx.lifecycle.r0<Void> scrollToTop;

    @Nullable
    private String searchId;

    @NotNull
    private final h searchScreenAnalytics;

    @NotNull
    private final yn.d0 searchSuggestionsRepository;

    @NotNull
    private final androidx.lifecycle.r0<String> searchText;

    @NotNull
    private final androidx.lifecycle.p0<String> searchTextUpdate;

    @NotNull
    private final AtomicBoolean searching;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showCancelButton;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showLoadingIcon;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ListError> showOffline;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showSearchIcon;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showSearchResults;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> showXIcon;
    private boolean suggestedSearchExecuting;

    @NotNull
    private final androidx.lifecycle.m0<List<com.disney.wdpro.commons.adapter.g>> suggestions;
    private static final String TAG = l0.class.getSimpleName();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/lifecycle/n0;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commons/adapter/g;", "Lkotlin/collections/ArrayList;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.search.SearchScreenViewModel$3$1", f = "SearchScreenViewModel.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_AC4}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<SAYTItem> $it;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.search.l0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.search.SearchScreenViewModel$3$1$1", f = "SearchScreenViewModel.kt", i = {0, 0, 0, 1, 1}, l = {221, 227}, m = "invokeSuspend", n = {"saytItems", "searchTextValue", "suggestionItems", "saytItems", "searchTextValue"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"}, v = 1)
        static final class C0021a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>> $$this$liveData;
            final /* synthetic */ List<SAYTItem> $it;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ l0 this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.facilityui.search.l0$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.facilityui.search.SearchScreenViewModel$3$1$1$1", f = "SearchScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0022a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ l0 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0022a(l0 l0Var, Continuation<? super C0022a> continuation) {
                    super(2, continuation);
                    this.this$0 = l0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0022a(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.m0();
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0021a(l0 l0Var, List<SAYTItem> list, androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>> n0Var, Continuation<? super C0021a> continuation) {
                super(2, continuation);
                this.this$0 = l0Var;
                this.$it = list;
                this.$$this$liveData = n0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0021a(this.this$0, this.$it, this.$$this$liveData, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:35:0x0161, code lost:
            
                if (r5.emit(r2, r17) == r1) goto L36;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                ArrayList arrayList;
                String str;
                ArrayList arrayList2;
                String str2;
                List<SAYTItem> list;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        str2 = (String) this.L$1;
                        arrayList2 = (ArrayList) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                str = (String) this.this$0.searchText.getValue();
                l0 l0Var = this.this$0;
                l0Var.lastQuery = (String) l0Var.searchText.getValue();
                if (str == null) {
                    androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>> n0Var = this.$$this$liveData;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$2 = null;
                    this.label = 2;
                } else if (!this.this$0.i0(str) || (list = this.$it) == null) {
                    ArrayList arrayList3 = new ArrayList();
                    if (str.length() > 0) {
                        arrayList3.add(new SAYTCell(Boxing.boxInt(n2.icon_search), str, null, null, true, null, 32, null));
                    }
                    CoroutineContext coroutineContext = s1.a(this.this$0).getCoroutineContext();
                    C0022a c0022a = new C0022a(this.this$0, null);
                    this.L$0 = arrayList;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList3);
                    this.label = 1;
                    if (kotlinx.coroutines.i.g(coroutineContext, c0022a, this) != coroutine_suspended) {
                        arrayList2 = arrayList;
                        str2 = str;
                    }
                } else {
                    for (SAYTItem sAYTItem : list) {
                        arrayList.add(new SAYTCell(null, sAYTItem.getEmphasizedTitle(), SearchItemType.DEEPLINK_CONTAINER == sAYTItem.getType() ? new DeepLinkNavigationEntry.b(sAYTItem.getDeepLinkUrl()).k() : new DeepLinkNavigationEntry.b().m(this.this$0.getContext().getResources().getString(n2.deeplink_schema)).j("finder").h("detail").i("facilityId", sAYTItem.getId()).k(), sAYTItem.getIconId(), false, sAYTItem.getId()));
                    }
                    arrayList.add(new SAYTCell(Boxing.boxInt(n2.icon_search), str, null, null, true, null, 32, null));
                    this.this$0.lastSearchType = l0.SEARCH_TYPE_SUGGESTED;
                    androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>> n0Var2 = this.$$this$liveData;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$2 = null;
                    this.label = 2;
                }
                return coroutine_suspended;
                this.this$0.lastSearchType = l0.SEARCH_TYPE_DEFAULT;
                str = str2;
                arrayList = arrayList2;
                androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>> n0Var3 = this.$$this$liveData;
                this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.L$2 = null;
                this.label = 2;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<SAYTItem> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$it = list;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.lifecycle.n0<ArrayList<com.disney.wdpro.commons.adapter.g>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = l0.this.new a(this.$it, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            androidx.lifecycle.n0 n0Var = (androidx.lifecycle.n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.l0 l0Var = l0.this.ioDispatcher;
                C0021a c0021a = new C0021a(l0.this, this.$it, n0Var, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0Var, c0021a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", "", "Lcom/disney/wdpro/facility/model/SAYTItem;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.search.SearchScreenViewModel$searchTextRequest$1$1", f = "SearchScreenViewModel.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<androidx.lifecycle.n0<List<? extends SAYTItem>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $input;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.facilityui.search.SearchScreenViewModel$searchTextRequest$1$1$1", f = "SearchScreenViewModel.kt", i = {0, 0, 0, 1}, l = {136, TsExtractor.TS_STREAM_TYPE_DTS}, m = "invokeSuspend", n = {"$this$withContext", "it", "$i$a$-also-SearchScreenViewModel$searchTextRequest$1$1$1$2", "$this$withContext"}, s = {"L$0", "L$2", "I$0", "L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nSearchScreenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreenViewModel.kt\ncom/disney/wdpro/facilityui/search/SearchScreenViewModel$searchTextRequest$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,586:1\n1#2:587\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ androidx.lifecycle.n0<List<SAYTItem>> $$this$liveData;
            final /* synthetic */ String $input;
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ l0 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l0 l0Var, String str, androidx.lifecycle.n0<List<SAYTItem>> n0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = l0Var;
                this.$input = str;
                this.$$this$liveData = n0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$input, this.$$this$liveData, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
            
                if (r7.emit(r2, r6) == r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00ab, code lost:
            
                if (r7.emit(r2, r6) == r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00ad, code lost:
            
                return r1;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                List items;
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                    } else if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.i0(this.$input)) {
                        l0 l0Var = this.this$0;
                        String str = this.$input;
                        try {
                            Result.Companion companion = Result.Companion;
                            SAYTItemResultsData sAYTItemResultsDataF = l0Var.getFacilityManager().f(str);
                            l0Var.searchId = sAYTItemResultsDataF != null ? sAYTItemResultsDataF.getSearchId() : null;
                            List list = (sAYTItemResultsDataF == null || (items = sAYTItemResultsDataF.getItems()) == null) ? null : CollectionsKt.toList(items);
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            obj2 = Result.constructor-impl(list);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        Object obj3 = Result.isFailure-impl(obj2) ? null : obj2;
                        androidx.lifecycle.n0<List<SAYTItem>> n0Var = this.$$this$liveData;
                        List list2 = (List) obj3;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = obj3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                        this.I$0 = 0;
                        this.label = 1;
                    } else {
                        androidx.lifecycle.n0<List<SAYTItem>> n0Var2 = this.$$this$liveData;
                        List listEmptyList = CollectionsKt.emptyList();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.label = 2;
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$input = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.lifecycle.n0<List<SAYTItem>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = l0.this.new d(this.$input, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            androidx.lifecycle.n0 n0Var = (androidx.lifecycle.n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.l0 l0Var = l0.this.ioDispatcher;
                a aVar = new a(l0.this, this.$input, n0Var, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0Var, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public l0(@NotNull Context context, @NotNull StickyEventBus stickyEventBus, @NotNull y0 y0Var, @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull yn.d0 d0Var, @NotNull h hVar, @NotNull com.disney.wdpro.commons.monitor.v vVar, @NotNull List<ro.w> list, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull kotlinx.coroutines.l0 l0Var, @Named("ioDispatcher") @NotNull kotlinx.coroutines.l0 l0Var2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(y0Var, "config");
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        Intrinsics.checkNotNullParameter(d0Var, "searchSuggestionsRepository");
        Intrinsics.checkNotNullParameter(hVar, "searchScreenAnalytics");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(list, "facilityTypes");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "ioDispatcher");
        this.context = context;
        this.bus = stickyEventBus;
        this.config = y0Var;
        this.facilityManager = nVar;
        this.searchSuggestionsRepository = d0Var;
        this.searchScreenAnalytics = hVar;
        this.reachabilityMonitor = vVar;
        this.facilityTypes = list;
        this.appVersionUtils = aVar;
        this.dispatcher = l0Var;
        this.ioDispatcher = l0Var2;
        this.showSearchIcon = new androidx.lifecycle.r0<>();
        this.showXIcon = new androidx.lifecycle.r0<>();
        this.showLoadingIcon = new androidx.lifecycle.r0<>();
        androidx.lifecycle.r0<Boolean> r0Var = new androidx.lifecycle.r0<>();
        this.showSearchResults = r0Var;
        androidx.lifecycle.r0<String> r0Var2 = new androidx.lifecycle.r0<>();
        this.searchText = r0Var2;
        androidx.lifecycle.r0<Boolean> r0Var3 = new androidx.lifecycle.r0<>();
        this.hideKeyboardToggle = r0Var3;
        this.facilitiesFound = new androidx.lifecycle.r0<>();
        androidx.lifecycle.r0<Boolean> r0Var4 = new androidx.lifecycle.r0<>();
        this.showCancelButton = r0Var4;
        this.scrollToTop = new androidx.lifecycle.r0<>();
        this.showOffline = new com.disney.wdpro.commons.livedata.b<>();
        this.navigate = new com.disney.wdpro.commons.livedata.b<>();
        this.saytResults = new androidx.lifecycle.r0();
        androidx.lifecycle.p0<String> p0Var = new androidx.lifecycle.p0<>();
        this.searchTextUpdate = p0Var;
        com.disney.wdpro.commons.livedata.b<Void> bVar = new com.disney.wdpro.commons.livedata.b<>();
        this.requestSuggestions = bVar;
        this.facilitySelected = new com.disney.wdpro.commons.livedata.b<>();
        this.category = new androidx.lifecycle.r0<>();
        this.lastSearchType = SEARCH_TYPE_DEFAULT;
        this.searching = new AtomicBoolean(false);
        this.enableSAYTUpdates = true;
        m0();
        Boolean bool = Boolean.FALSE;
        r0Var3.setValue(bool);
        r0Var4.setValue(bool);
        r0Var.setValue(bool);
        p0Var.addSource(r0Var2, new c(new Function1() { // from class: com.disney.wdpro.facilityui.search.g0
            public final Object invoke(Object obj) {
                return l0.M(this.a, (String) obj);
            }
        }));
        androidx.lifecycle.m0 m0VarI = q1.i(p0Var, new Function1() { // from class: com.disney.wdpro.facilityui.search.h0
            public final Object invoke(Object obj) {
                return l0.N(this.a, (String) obj);
            }
        });
        this.suggestions = q1.g(q1.g(bVar, new Function1() { // from class: com.disney.wdpro.facilityui.search.i0
            public final Object invoke(Object obj) {
                return l0.P(this.a, (Void) obj);
            }
        }), new Function1() { // from class: com.disney.wdpro.facilityui.search.j0
            public final Object invoke(Object obj) {
                return l0.Q(this.a, (SearchSuggestionData) obj);
            }
        });
        this.saytResults = q1.i(m0VarI, new Function1() { // from class: com.disney.wdpro.facilityui.search.k0
            public final Object invoke(Object obj) {
                return l0.R(this.a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(l0 l0Var, String str) {
        if (l0Var.i0((String) l0Var.searchText.getValue())) {
            l0Var.enableSAYTUpdates = true;
        }
        if (l0Var.suggestedSearchExecuting) {
            l0Var.enableSAYTUpdates = false;
            l0Var.suggestedSearchExecuting = false;
        }
        if (l0Var.enableSAYTUpdates) {
            l0Var.searchTextUpdate.setValue(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 N(l0 l0Var, String str) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, l0Var.new d(str, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchSuggestionData P(l0 l0Var, Void r1) {
        return l0Var.searchSuggestionsRepository.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Q(l0 l0Var, SearchSuggestionData searchSuggestionData) {
        String title;
        ArrayList arrayList = new ArrayList();
        String str = (String) l0Var.searchText.getValue();
        if (str != null && str.length() > 0) {
            arrayList.add(new SAYTCell(Integer.valueOf(n2.icon_search), str, null, null, true, null, 32, null));
        }
        if (searchSuggestionData != null) {
            String title2 = searchSuggestionData.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            arrayList.add(new SuggestedSearchCellModel(title2, null, true, null));
            List suggestions = searchSuggestionData.getSuggestions();
            Intrinsics.checkNotNullExpressionValue(suggestions, "getSuggestions(...)");
            ArrayList<SearchSuggestion> arrayList2 = new ArrayList();
            for (Object obj : suggestions) {
                SearchSuggestion searchSuggestion = (SearchSuggestion) obj;
                if (l0Var.appVersionUtils.b(searchSuggestion.getMinappVersion(), false) && (title = searchSuggestion.getTitle()) != null && title.length() != 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (SearchSuggestion searchSuggestion2 : arrayList2) {
                String deeplink = searchSuggestion2.getDeeplink();
                DeepLinkNavigationEntry deepLinkNavigationEntryK = deeplink != null ? new DeepLinkNavigationEntry.b(deeplink).k() : null;
                String title3 = searchSuggestion2.getTitle();
                if (title3 == null) {
                    title3 = "";
                }
                arrayList3.add(new SuggestedSearchCellModel(title3, deepLinkNavigationEntryK, false, searchSuggestion2.getKeyword()));
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 R(l0 l0Var, List list) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, l0Var.new a(list, null), 3, (Object) null);
    }

    private final void c0() {
        this.showOffline.postValue(new ListError(com.disney.wdpro.commons.utils.m.a(this.context.getString(n2.finder_list_internet_required)), com.disney.wdpro.commons.utils.m.a(this.context.getString(n2.finder_list_please_check_connection))));
    }

    private final void d0(String query) {
        if (this.searching.getAndSet(true)) {
            return;
        }
        this.showLoadingIcon.setValue(Boolean.TRUE);
        this.showSearchIcon.setValue(Boolean.FALSE);
        j0(false);
        this.facilityManager.v(query);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i0(String searchText) {
        if (searchText != null) {
            return searchText.length() >= 3 || com.disney.wdpro.facilityui.util.z.a(searchText);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0() {
        this.requestSuggestions.call();
    }

    private final void r0(List<? extends ro.x> finderItems) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : finderItems) {
            if (((ro.x) obj).v1() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ro.x) it.next()).v1().getType());
        }
        Facility.FacilityDataType[] facilityDataTypeArr = new Facility.FacilityDataType[0];
        for (ro.w.a aVar : CollectionsKt.toSet(arrayList2)) {
            com.disney.wdpro.facilityui.util.n.Companion companion = com.disney.wdpro.facilityui.util.n.INSTANCE;
            Intrinsics.checkNotNull(aVar);
            Facility.FacilityDataType[] facilityDataTypeArrC = companion.c(aVar);
            if (facilityDataTypeArrC == null) {
                facilityDataTypeArrC = new Facility.FacilityDataType[0];
            }
            facilityDataTypeArr = (Facility.FacilityDataType[]) ArraysKt.plus(facilityDataTypeArr, facilityDataTypeArrC);
        }
        this.facilityManager.m(TAG, (Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
    }

    private final void s0(List<? extends ro.x> finderItems) {
        y().addSource(this.facilityManager.i(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.search.f0
            public final Object invoke(Object obj) {
                return l0.t0(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(l0 l0Var, com.disney.wdpro.facilityui.event.i iVar) {
        l0Var.y().setValue(iVar);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    public void A(@NotNull ro.x item, int index) {
        Intrinsics.checkNotNullParameter(item, "item");
        h hVar = this.searchScreenAnalytics;
        String str = this.lastQuery;
        if (str == null) {
            str = "";
        }
        List list = (List) this.facilitiesFound.getValue();
        hVar.d(str, index, list != null ? list.size() : 0);
        this.facilitySelected.setValue(new Pair(item, new ro.q.a().h()));
        this.facilityManager.e(this.searchId, item.getId(), item.getName(), index - 1);
    }

    @NotNull
    public final androidx.lifecycle.r0<String> A0() {
        return this.searchText;
    }

    public final void B0(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.showXIcon.setValue(Boolean.valueOf(text.length() > 0));
        if (Intrinsics.areEqual(this.searchText.getValue(), text.toString())) {
            return;
        }
        this.searchText.setValue(text.toString());
        if (this.enableSAYTUpdates) {
            this.showSearchResults.setValue(Boolean.FALSE);
        }
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> C0() {
        return this.showCancelButton;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.livedata.b<ListError> D() {
        return this.showOffline;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @Nullable
    public androidx.lifecycle.m0<Boolean> E() {
        return null;
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> E0() {
        return this.showLoadingIcon;
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> F0() {
        return this.showSearchIcon;
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> G0() {
        return this.showSearchResults;
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> H0() {
        return this.showXIcon;
    }

    @NotNull
    public final androidx.lifecycle.m0<List<com.disney.wdpro.commons.adapter.g>> J0() {
        return this.suggestions;
    }

    public final void Z() {
        CharSequence charSequence;
        if (this.lastQuery == null || (charSequence = (CharSequence) this.searchText.getValue()) == null || charSequence.length() == 0 || StringsKt.equals$default((String) this.searchText.getValue(), this.lastQuery, false, 2, (Object) null)) {
            this.searchText.setValue((Object) null);
            androidx.lifecycle.r0<Boolean> r0Var = this.showCancelButton;
            Boolean bool = Boolean.FALSE;
            r0Var.setValue(bool);
            this.showSearchResults.setValue(bool);
            this.lastQuery = null;
            this.lastSearchType = SEARCH_TYPE_DEFAULT;
            this.enableSAYTUpdates = true;
        } else {
            this.searchText.setValue(this.lastQuery);
            this.facilitiesFound.setValue((List) this.facilitiesFound.getValue());
            this.showSearchResults.setValue(Boolean.TRUE);
        }
        this.searching.set(false);
        j0(false);
    }

    public final void a0() {
        Object value = this.showSearchResults.getValue();
        Intrinsics.checkNotNull(value);
        if (((Boolean) value).booleanValue()) {
            this.enableSAYTUpdates = false;
        }
        this.searchText.setValue((Object) null);
        if (!Intrinsics.areEqual(this.lastSearchType, SEARCH_TYPE_RECENT)) {
            this.lastSearchType = SEARCH_TYPE_DEFAULT;
        }
        this.lastQuery = "";
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r0<CategoryListItem> s() {
        return this.category;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.livedata.b<Pair<ro.x, ro.q>> t() {
        return this.facilitySelected;
    }

    @NotNull
    /* JADX INFO: renamed from: f0, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r0<List<ro.x>> u() {
        return this.facilitiesFound;
    }

    @NotNull
    /* JADX INFO: renamed from: h0, reason: from getter */
    public final com.disney.wdpro.facilityui.manager.n getFacilityManager() {
        return this.facilityManager;
    }

    public final void j0(boolean calledFromTouchEvent) {
        if (!calledFromTouchEvent) {
            androidx.lifecycle.r0<Boolean> r0Var = this.hideKeyboardToggle;
            Boolean bool = (Boolean) r0Var.getValue();
            r0Var.setValue(bool != null ? Boolean.valueOf(!bool.booleanValue()) : null);
            return;
        }
        if (this.saytResults.getValue() != null) {
            if (this.saytResults.getValue() == null) {
                return;
            }
            Object value = this.saytResults.getValue();
            Intrinsics.checkNotNull(value);
            if (!((ArrayList) value).isEmpty()) {
                return;
            }
        }
        androidx.lifecycle.r0<Boolean> r0Var2 = this.hideKeyboardToggle;
        Boolean bool2 = (Boolean) r0Var2.getValue();
        r0Var2.setValue(bool2 != null ? Boolean.valueOf(!bool2.booleanValue()) : null);
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> k0() {
        return this.hideKeyboardToggle;
    }

    public final void l0() {
        this.searchScreenAnalytics.j();
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<NavigationEntry<?>> n0() {
        return this.navigate;
    }

    @Subscribe
    public final void o0(@NotNull com.disney.wdpro.facilityui.manager.n.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.searching.getAndSet(false)) {
            this.lastQuery = event.a();
            this.lastSearchType = SEARCH_TYPE_RECENT;
            List<? extends ro.x> list = (List) event.getPayload();
            this.facilitiesFound.setValue(list);
            androidx.lifecycle.r0<Boolean> r0Var = this.showSearchResults;
            Boolean bool = Boolean.TRUE;
            r0Var.setValue(bool);
            this.category.setValue((Object) null);
            if (list != null) {
                s0(list);
                r0(list);
            }
            this.showLoadingIcon.setValue(Boolean.FALSE);
            this.showSearchIcon.setValue(bool);
            j0(false);
            h hVar = this.searchScreenAnalytics;
            String str = this.lastQuery;
            if (str == null) {
                str = "";
            }
            List list2 = (List) this.facilitiesFound.getValue();
            hVar.c(str, list2 != null ? list2.size() : 0);
            this.searchId = event.b();
        }
    }

    @Subscribe
    public final void p0(@NotNull com.disney.wdpro.facilityui.event.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.a(), TAG)) {
            x().setValue(event);
        }
    }

    public final void pause() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
    }

    public final void q0(@Nullable List<AudioRecordingConfiguration> configs) {
        if (configs != null) {
            if (configs.isEmpty() || this.recordingText) {
                if (this.recordingText && configs.isEmpty()) {
                    this.recordingText = false;
                    return;
                }
                return;
            }
            AudioDeviceInfo audioDevice = ((AudioRecordingConfiguration) CollectionsKt.first(configs)).getAudioDevice();
            if (audioDevice != null) {
                if (this.searchScreenAnalytics.b(audioDevice.getType())) {
                    this.recordingText = true;
                    this.searchScreenAnalytics.k();
                }
            }
        }
    }

    public final void resume() {
        List<String> listEmptyList;
        if (this.isRegistered) {
            return;
        }
        this.bus.register(this);
        try {
            String str = this.lastSearchType;
            listEmptyList = null;
            if (Intrinsics.areEqual(str, SEARCH_TYPE_RECENT)) {
                List list = (List) this.facilitiesFound.getValue();
                if (list != null) {
                    List list2 = list;
                    listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        listEmptyList.add(((ro.x) it.next()).getName());
                    }
                }
            } else if (Intrinsics.areEqual(str, SEARCH_TYPE_SUGGESTED)) {
                ArrayList arrayList = (ArrayList) this.saytResults.getValue();
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (obj instanceof SAYTCell) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (!((SAYTCell) obj2).getIsSearchButton()) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList3) {
                        if (((SAYTCell) obj3).getText() != null) {
                            arrayList4.add(obj3);
                        }
                    }
                    listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        String text = ((SAYTCell) it2.next()).getText();
                        Intrinsics.checkNotNull(text);
                        listEmptyList.add(text);
                    }
                }
            } else {
                m0();
                List list3 = (List) this.suggestions.getValue();
                if (list3 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : list3) {
                        if (obj4 instanceof SuggestedSearchCellModel) {
                            arrayList5.add(obj4);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : arrayList5) {
                        if (!((SuggestedSearchCellModel) obj5).getIsHeader()) {
                            arrayList6.add(obj5);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj6 : arrayList6) {
                        if (((SuggestedSearchCellModel) obj6).getText() != null) {
                            arrayList7.add(obj6);
                        }
                    }
                    listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                    Iterator it3 = arrayList7.iterator();
                    while (it3.hasNext()) {
                        String text2 = ((SuggestedSearchCellModel) it3.next()).getText();
                        Intrinsics.checkNotNull(text2);
                        listEmptyList.add(text2);
                    }
                }
            }
        } catch (ClassCastException unused) {
            listEmptyList = CollectionsKt.emptyList();
        }
        h hVar = this.searchScreenAnalytics;
        String str2 = this.lastSearchType;
        String str3 = this.lastQuery;
        if (str3 == null) {
            str3 = "";
        }
        int size = listEmptyList != null ? listEmptyList.size() : 0;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        hVar.e(str2, str3, size, listEmptyList);
        this.isRegistered = true;
    }

    @NotNull
    public final androidx.lifecycle.m0<ArrayList<com.disney.wdpro.commons.adapter.g>> u0() {
        return this.saytResults;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    public com.disney.wdpro.facilityui.util.s v() {
        return com.disney.wdpro.facilityui.util.s.HIDDEN;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @NotNull
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r0<Void> C() {
        return this.scrollToTop;
    }

    public final void w0() {
        Object value = this.showCancelButton.getValue();
        Intrinsics.checkNotNull(value);
        if (((Boolean) value).booleanValue()) {
            return;
        }
        this.showCancelButton.setValue(Boolean.TRUE);
    }

    public final void x0(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        if (this.reachabilityMonitor.r() == null || !this.reachabilityMonitor.r().b()) {
            c0();
            this.showSearchResults.setValue(Boolean.TRUE);
        } else {
            d0(query);
            ArrayList arrayList = (ArrayList) this.saytResults.getValue();
            this.searchScreenAnalytics.h(query, arrayList != null ? arrayList.size() - 1 : 0);
        }
    }

    public final void y0(int screenVariantValue) {
        this.searchScreenAnalytics.a(screenVariantValue);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.l0
    @Nullable
    public Boolean z() {
        return null;
    }

    public final void z0(@NotNull uo.c suggestedSearch, int position) {
        Intrinsics.checkNotNullParameter(suggestedSearch, "suggestedSearch");
        if (this.reachabilityMonitor.r() == null || !this.reachabilityMonitor.r().b()) {
            c0();
            this.showSearchResults.setValue(Boolean.TRUE);
            return;
        }
        if (this.searching.get() || suggestedSearch.getText() == null) {
            return;
        }
        if (!(suggestedSearch instanceof SAYTCell)) {
            this.searchScreenAnalytics.i(suggestedSearch.getText());
        } else if (this.searchText.getValue() != null && this.saytResults.getValue() != null) {
            SAYTCell sAYTCell = (SAYTCell) suggestedSearch;
            if (sAYTCell.getIsSearchButton()) {
                h hVar = this.searchScreenAnalytics;
                Object value = this.searchText.getValue();
                Intrinsics.checkNotNull(value);
                Object value2 = this.saytResults.getValue();
                Intrinsics.checkNotNull(value2);
                hVar.g((String) value, ((ArrayList) value2).size() - 1);
            } else {
                h hVar2 = this.searchScreenAnalytics;
                Object value3 = this.searchText.getValue();
                Intrinsics.checkNotNull(value3);
                Object value4 = this.saytResults.getValue();
                Intrinsics.checkNotNull(value4);
                hVar2.f((String) value3, ((ArrayList) value4).size() - 1, sAYTCell.g(this.context).toString(), position);
                this.facilityManager.e(this.searchId, sAYTCell.getId(), suggestedSearch.getText(), position);
            }
        }
        if (suggestedSearch.b() != null) {
            this.navigate.setValue(suggestedSearch.b());
        } else if (suggestedSearch.getKeywords() != null) {
            this.suggestedSearchExecuting = true;
            this.searchText.setValue(suggestedSearch.getKeywords());
            Object value5 = this.showCancelButton.getValue();
            Intrinsics.checkNotNull(value5);
            if (!((Boolean) value5).booleanValue()) {
                this.showCancelButton.setValue(Boolean.TRUE);
            }
            d0(suggestedSearch.getKeywords());
        }
        j0(false);
    }
}

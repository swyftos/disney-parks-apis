package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.d;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.k0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.l0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.z;
import com.disney.wdpro.fnb.commons.util.o;
import com.disney.wdpro.fnb.commons.util.u;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.data.gallery.LocationMediaGallery;
import com.disney.wdpro.opp.dine.common.data.gallery.MediaGalleryItem;
import com.disney.wdpro.opp.dine.common.data.gallery.MobileOrderMediaGallery;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiArrivalWindowExtKt;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiHighlight;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiIconKt;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiLabel;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiMedia;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiMediaKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderAvailabilityResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderSection;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.utils.HomeScreenUtils;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderPeptasiaCodesKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardModel;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import op.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import rp.e;
import xp.a;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0099\u00012\u00020\u0001:\u0006\u009a\u0001\u009b\u0001\u0099\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001eH\u0002¢\u0006\u0004\b&\u0010'J#\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001bH\u0002¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b/\u0010*J#\u00101\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b1\u0010*J#\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b2\u0010*J\u001f\u00107\u001a\u0002062\u0006\u00103\u001a\u00020\u001c2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\u001f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u001bH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020;H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u001fH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ#\u0010N\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\bN\u0010*JE\u0010R\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\b\u0010P\u001a\u0004\u0018\u00010 2\b\u0010Q\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bR\u0010SJ!\u0010W\u001a\u00020V2\b\u0010U\u001a\u0004\u0018\u00010T2\u0006\u00103\u001a\u00020\u001cH\u0002¢\u0006\u0004\bW\u0010XJ#\u0010[\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0Y2\u0006\u0010Z\u001a\u00020\u001fH\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010^\u001a\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010]H\u0002¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u0004\u0018\u00010\u001f2\u0006\u0010`\u001a\u00020 H\u0002¢\u0006\u0004\ba\u0010bJ+\u0010f\u001a\b\u0012\u0004\u0012\u00020c0\u001b2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u001b2\u0006\u0010e\u001a\u00020\u001fH\u0002¢\u0006\u0004\bf\u0010gJ \u0010m\u001a\u00020l2\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020jH\u0096@¢\u0006\u0004\bm\u0010nJ\u0015\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\bo\u0010-J\u001b\u0010p\u001a\u0004\u0018\u00010J2\b\u0010Z\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bp\u0010qJ$\u0010s\u001a\b\u0012\u0004\u0012\u00020+0\u001b2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020+0\u001bH\u0096@¢\u0006\u0004\bs\u0010tJ\u0016\u0010u\u001a\b\u0012\u0004\u0012\u00020+0\u001bH\u0096@¢\u0006\u0004\bu\u0010vJ\u001f\u0010z\u001a\u00020\u001f2\u0006\u0010x\u001a\u00020w2\u0006\u0010y\u001a\u00020wH\u0007¢\u0006\u0004\bz\u0010{J\u001f\u0010~\u001a\u00020}2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010|\u001a\u000204H\u0007¢\u0006\u0004\b~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001bH\u0016¢\u0006\u0005\b\u0080\u0001\u0010-J!\u0010\u0081\u0001\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0016¢\u0006\u0005\b\u0081\u0001\u0010'R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0082\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0083\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0084\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0085\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0086\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0087\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0088\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0089\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u008a\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u008b\u0001R\u0017\u0010i\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u008c\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R'\u0010\u0090\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001f\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R?\u0010\u0096\u0001\u001a(\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0094\u0001j\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f`\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R7\u0010\u0098\u0001\u001a \u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020?0\u0094\u0001j\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020?`\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0097\u0001¨\u0006\u009c\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "utils", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "isGuestOnPropertyUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "filterLocationsUseCase", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", "Lrp/e;", "buildDefaultErrorModel", "()Lrp/e;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "allLocations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderSection;", "buildMapSections", "(Ljava/util/List;)Ljava/util/Map;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sortMapSections", "()V", "getMapSectionsCopy", "()Ljava/util/Map;", "locationsFiltered", "buildSectionsToShow", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "buildMobileSectionsModels", "()Ljava/util/List;", "listMobileOrderLocations", "getFilteredList", "sections", "sortOnPropertySections", "sortOffPropertySections", "location", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;", "headerToggleId", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/l0;", "buildLocationStatusModel", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/l0;", "buildRestaurantHoursText", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "arrivalWindows", "buildNextArrivalWindowText", "(Ljava/util/List;)Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hours", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cleanUpTimeInHours", "(D)Ljava/lang/Object;", "arrivalWindow", "buildArrivalWindowDisplayText", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;)Ljava/lang/String;", "timeStamp", "formatArrivalWindowTime", "(Ljava/lang/String;)Ljava/lang/String;", "Lro/x;", "finderItem", "getLocationDistance", "(Lro/x;)Ljava/lang/String;", "sortSectionList", "order", "otherLocationsSection", "unavailableSection", "sortSectionsWithProvidedOrder", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderSection;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderSection;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/common/data/gallery/MobileOrderMediaGallery;", "mediaGalleryImages", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "buildMediaStory", "(Lcom/disney/wdpro/opp/dine/common/data/gallery/MobileOrderMediaGallery;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", "firstAndRemove", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderSection;", "Lkotlin/Function1;", "getDirectionsActionListener", "()Lkotlin/jvm/functions/Function1;", "section", "getHeaderCount", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderSection;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "locations", "sectionId", "sortLocations", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocationCardActionListener;", "listener", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchFromRemote", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderListSectionResponse;", "getList", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocationCardActionListener;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMobileOrderLocations", "getFinderItem", "(Ljava/lang/String;)Lro/x;", "existingSections", "applyNearbyFilterIfEnabled", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateListSort", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTimeInMinutes", "endTimeInMinutes", "buildIntervalTimeInMinutesOrHours", "(JJ)Ljava/lang/String;", "filterId", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "buildArrivalWindowCard", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "getAnalyticsAffiliationsValue", "getMapOfAffiliations", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocationCardActionListener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "onPropertyResult", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "mapSections", "Ljava/util/Map;", "filteredMobileOrderLocations", "Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "gatedLocationsAffiliations", "Ljava/util/HashMap;", "distancesMap", "Companion", "LocationCardActionListener", "LocalListSection", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFetchHomeLocationsUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FetchHomeLocationsUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,777:1\n996#2:778\n1025#2,3:779\n1028#2,3:789\n382#3,7:782\n488#3,7:812\n382#3,7:847\n126#4:792\n153#4,3:793\n126#4:819\n153#4,3:820\n216#4,2:857\n1208#5,2:796\n1236#5,4:798\n1208#5,2:802\n1236#5,4:804\n1563#5:808\n1634#5,3:809\n3301#5,10:823\n3301#5,10:833\n1491#5:843\n1516#5,3:844\n1519#5,3:854\n1573#5:859\n1604#5,3:860\n1563#5:863\n1634#5,3:864\n1563#5:867\n1634#5,3:868\n1607#5:871\n295#5,2:872\n1056#5:874\n1563#5:875\n1634#5,3:876\n1193#5,2:879\n1267#5,4:881\n1056#5:885\n1869#5,2:886\n1563#5:889\n1634#5,3:890\n295#5,2:893\n774#5:895\n865#5,2:896\n1056#5:898\n1#6:888\n*S KotlinDebug\n*F\n+ 1 FetchHomeLocationsUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl\n*L\n165#1:778\n165#1:779,3\n165#1:789,3\n165#1:782,7\n212#1:812,7\n241#1:847,7\n165#1:792\n165#1:793,3\n218#1:819\n218#1:820,3\n242#1:857,2\n186#1:796,2\n186#1:798,4\n200#1:802,2\n200#1:804,4\n210#1:808\n210#1:809,3\n231#1:823,10\n236#1:833,10\n241#1:843\n241#1:844,3\n241#1:854,3\n252#1:859\n252#1:860,3\n274#1:863\n274#1:864,3\n276#1:867\n276#1:868,3\n252#1:871\n335#1:872,2\n382#1:874\n383#1:875\n383#1:876,3\n593#1:879,2\n593#1:881,4\n648#1:885\n670#1:886,2\n688#1:889\n688#1:890,3\n710#1:893,2\n742#1:895\n742#1:896,2\n755#1:898\n*E\n"})
public final class FetchHomeLocationsUseCaseImpl implements FetchHomeLocationsUseCase {

    @NotNull
    private static final String DEFAULT_CLOCK_ICON = "E27B";
    private static final int DISPLAY_AS_MINUTES_MAX = 120;

    @Deprecated
    @NotNull
    public static final String EMPTY_STRING = "";
    private static final double HOUR_IN_MINUTES = 60.0d;

    @NotNull
    private static final String MAP_ICON_CODE = "E200";
    private static final int MILE_IN_FOOT = 5280;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private HashMap<String, Double> distancesMap;

    @NotNull
    private final FilterLocationsUseCase filterLocationsUseCase;

    @NotNull
    private List<MobileOrderLocation> filteredMobileOrderLocations;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private HashMap<String, String> gatedLocationsAffiliations;

    @NotNull
    private final IsGuestOnPropertyUseCase isGuestOnPropertyUseCase;

    @NotNull
    private LocationCardActionListener listener;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @Nullable
    private Map<String, MobileOrderSection> mapSections;

    @Nullable
    private IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final MobileOrderLocationsRepository repository;

    @NotNull
    private final MobileOrderHomeResourceWrapper resourceWrapper;

    @NotNull
    private final HomeScreenUtils utils;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "EMPTY_STRING", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MAP_ICON_CODE", "DEFAULT_CLOCK_ICON", "DISPLAY_AS_MINUTES_MAX", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "HOUR_IN_MINUTES", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MILE_IN_FOOT", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocalListSection;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "UNAVAILABLE", "OTHER_LOCATIONS", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum LocalListSection {
        UNAVAILABLE("currently-unavailable-id", "Currently Unavailable"),
        OTHER_LOCATIONS("other-locations-id", "Other Locations");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String displayName;

        @NotNull
        private final String id;

        LocalListSection(String str, String str2) {
            this.id = str;
            this.displayName = str2;
        }

        @NotNull
        public static EnumEntries<LocalListSection> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FetchHomeLocationsUseCaseImpl$LocationCardActionListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onGetDirectionsCtaClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LocationCardActionListener {
        void onGetDirectionsCtaClicked(@NotNull String facilityId);
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MobileOrderFilterId.values().length];
            try {
                iArr[MobileOrderFilterId.AS_SOON_AS_POSSIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$applyNearbyFilterIfEnabled$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl", f = "FetchHomeLocationsUseCaseImpl.kt", i = {0}, l = {350}, m = "applyNearbyFilterIfEnabled", n = {"existingSections"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchHomeLocationsUseCaseImpl.this.applyNearbyFilterIfEnabled(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$getDirectionsActionListener$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00321 extends FunctionReferenceImpl implements Function1<String, Unit> {
        C00321(Object obj) {
            super(1, obj, LocationCardActionListener.class, "onGetDirectionsCtaClicked", "onGetDirectionsCtaClicked(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((LocationCardActionListener) ((CallableReference) this).receiver).onGetDirectionsCtaClicked(str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$getList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl", f = "FetchHomeLocationsUseCaseImpl.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {110, 115, 122}, m = "getList", n = {"listener", "onPropertyHasChanged", "fetchFromRemote", "listener", "onPropertyHasChanged", "fetchFromRemote", "listener", "onPropertyHasChanged", "locationsResponse", "fetchFromRemote"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0"}, v = 1)
    static final class C00331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00331(Continuation<? super C00331> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchHomeLocationsUseCaseImpl.this.getList(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$updateListSort$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl", f = "FetchHomeLocationsUseCaseImpl.kt", i = {}, l = {366}, m = "updateListSort", n = {}, s = {}, v = 1)
    static final class C00341 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00341(Continuation<? super C00341> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchHomeLocationsUseCaseImpl.this.updateListSort(this);
        }
    }

    @Inject
    public FetchHomeLocationsUseCaseImpl(@NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @NotNull MobileOrderLocationsRepository mobileOrderLocationsRepository, @NotNull HomeScreenUtils homeScreenUtils, @NotNull MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull OppConfiguration oppConfiguration, @NotNull IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, @NotNull FilterLocationsUseCase filterLocationsUseCase, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(mobileOrderLocationsRepository, "repository");
        Intrinsics.checkNotNullParameter(homeScreenUtils, "utils");
        Intrinsics.checkNotNullParameter(mobileOrderHomeResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(isGuestOnPropertyUseCase, "isGuestOnPropertyUseCase");
        Intrinsics.checkNotNullParameter(filterLocationsUseCase, "filterLocationsUseCase");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        this.filtersRepository = mobileOrderFiltersRepository;
        this.repository = mobileOrderLocationsRepository;
        this.utils = homeScreenUtils;
        this.resourceWrapper = mobileOrderHomeResourceWrapper;
        this.copyProvider = mobileOrderCopyProvider;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppConfiguration = oppConfiguration;
        this.isGuestOnPropertyUseCase = isGuestOnPropertyUseCase;
        this.filterLocationsUseCase = filterLocationsUseCase;
        this.liveConfigurations = mobileOrderLiveConfigurations;
        this.listener = new LocationCardActionListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$listener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl.LocationCardActionListener
            public void onGetDirectionsCtaClicked(String facilityId) {
                Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            }
        };
        this.filteredMobileOrderLocations = CollectionsKt.emptyList();
        this.gatedLocationsAffiliations = new HashMap<>();
        this.distancesMap = new HashMap<>();
    }

    private final String buildArrivalWindowDisplayText(AvailabilityApiArrivalWindow arrivalWindow) {
        String startDateTime = arrivalWindow.getStartDateTime();
        String endDateTime = arrivalWindow.getEndDateTime();
        if (startDateTime == null || endDateTime == null) {
            return EMPTY_STRING;
        }
        return this.resourceWrapper.arrivalTimeWindowInterval(AvailabilityApiArrivalWindowExtKt.isAvailableNow(arrivalWindow, this.oppTimeFormatter) ? this.resourceWrapper.getArrivalWindowNowText() : formatArrivalWindowTime(startDateTime), formatArrivalWindowTime(endDateTime));
    }

    private final e buildDefaultErrorModel() {
        return new e(y.n(this.resourceWrapper.getAvailabilityErrorIcon(), this.resourceWrapper.getAvailabilityErrorIcon()), a.o(), 0L, i0.b.k(), this.copyProvider.getErrorGettingAvailabilityServiceTitle(), 0L, 0L, this.copyProvider.getErrorGettingAvailabilityServiceCopy(), a.C(), 0L, (String) null, false, (Function0) null, 7780, (DefaultConstructorMarker) null);
    }

    private final l0 buildLocationStatusModel(MobileOrderLocation location, MobileOrderFilterId headerToggleId) {
        if (location.getClosed() || location.getClosedForRefurbishment()) {
            return new l0.b(this.copyProvider.getSectionItemClosed());
        }
        if (WhenMappings.$EnumSwitchMapping$0[headerToggleId.ordinal()] != 1) {
            return new l0.d(this.copyProvider.getSflOpenLabel(), buildRestaurantHoursText(location));
        }
        if (location.getArrivalWindows().isEmpty()) {
            return l0.c.INSTANCE;
        }
        return this.utils.isLocationOperatingButCurrentlyClosed(location.getFinderItem()) ? new l0.a(y.n(this.copyProvider.getRestaurantListClockIcon(), DEFAULT_CLOCK_ICON), this.copyProvider.getOpensAtLabel(), this.utils.getLocationOpenTime(location.getFinderItem())) : new l0.a(y.n(this.copyProvider.getRestaurantListClockIcon(), DEFAULT_CLOCK_ICON), this.copyProvider.getNextArrivalLabel(), buildNextArrivalWindowText(location.getArrivalWindows()));
    }

    private final Map<String, MobileOrderSection> buildMapSections(List<MobileOrderLocation> allLocations) {
        Sequence sequenceFilter = SequencesKt.filter(CollectionsKt.asSequence(allLocations), new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FetchHomeLocationsUseCaseImpl.buildMapSections$lambda$0((MobileOrderLocation) obj));
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceFilter) {
            String ancestorId = ((MobileOrderLocation) obj).getAncestorId();
            Object arrayList = linkedHashMap.get(ancestorId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(ancestorId, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) CollectionsKt.firstOrNull((List) entry.getValue());
            arrayList2.add(mobileOrderLocation != null ? new MobileOrderSection(mobileOrderLocation.getAncestorId(), mobileOrderLocation.getAncestorName(), (List) entry.getValue()) : null);
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(arrayList2);
        MobileOrderSection mobileOrderSection = new MobileOrderSection(LocalListSection.OTHER_LOCATIONS.getId(), this.copyProvider.getGetOtherLocationsSectionHeader(), null, 4, null);
        LocalListSection localListSection = LocalListSection.UNAVAILABLE;
        String id = localListSection.getId();
        String getUnavailableSectionHeader = this.copyProvider.getGetUnavailableSectionHeader();
        if (getUnavailableSectionHeader == null) {
            getUnavailableSectionHeader = localListSection.getDisplayName();
        }
        List list = CollectionsKt.toList(CollectionsKt.plus(listFilterNotNull, CollectionsKt.listOf(new MobileOrderSection[]{mobileOrderSection, new MobileOrderSection(id, getUnavailableSectionHeader, null, 4, null)})));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj2 : list) {
            linkedHashMap2.put(((MobileOrderSection) obj2).getSectionId(), obj2);
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildMapSections$lambda$0(MobileOrderLocation mobileOrderLocation) {
        Intrinsics.checkNotNullParameter(mobileOrderLocation, "it");
        return !StringsKt.isBlank(mobileOrderLocation.getAncestorId());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    private final LocationMediaStoryModel buildMediaStory(MobileOrderMediaGallery mediaGalleryImages, MobileOrderLocation location) {
        List listEmptyList;
        Map locations;
        LocationMediaGallery locationMediaGallery;
        String locationId = location.getLocationId();
        if (mediaGalleryImages == null || (locations = mediaGalleryImages.getLocations()) == null || (locationMediaGallery = (LocationMediaGallery) locations.get(y.e(locationId))) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List gallery = locationMediaGallery.getGallery();
            if (gallery != null) {
                List<MediaGalleryItem> list = gallery;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MediaGalleryItem mediaGalleryItem : list) {
                    String title = mediaGalleryItem.getTitle();
                    String str = EMPTY_STRING;
                    if (title == null) {
                        title = EMPTY_STRING;
                    }
                    String accessibility = mediaGalleryItem.getAccessibility();
                    if (accessibility == null) {
                        accessibility = mediaGalleryItem.getTitle();
                    }
                    String src = mediaGalleryItem.getSrc();
                    if (src != null) {
                        str = src;
                    }
                    arrayList.add(new LocationMediaStory(title, accessibility, str, location.getLocationName(), MobileOrderPeptasiaCodesKt.MAP_PIN));
                }
                listEmptyList = CollectionsKt.toList(arrayList);
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        return new LocationMediaStoryModel(listEmptyList, new LocationMediaStoryError(this.copyProvider.getMediaStoryErrorIcon(), this.copyProvider.getMediaStoryErrorDescription()), locationId, this.liveConfigurations.getMediaGalleryDurationInSeconds());
    }

    private final List<MobileOrderListSectionModel> buildMobileSectionsModels() {
        com.disney.wdpro.fnb.commons.compose.ui.components.location.e eVar;
        AvailabilityApiLabel label;
        String textColor;
        AvailabilityApiLabel label2;
        String backgroundColor;
        String text;
        MobileOrderFilterId mobileOrderFilterId = this.filtersRepository.getHeaderToggleEnabled().getMobileOrderFilterId();
        if (mobileOrderFilterId == null) {
            mobileOrderFilterId = MobileOrderFilterId.AS_SOON_AS_POSSIBLE;
        }
        List<MobileOrderSection> listBuildSectionsToShow = buildSectionsToShow(this.filteredMobileOrderLocations);
        List<MobileOrderSection> list = listBuildSectionsToShow;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MobileOrderSection mobileOrderSection = (MobileOrderSection) obj;
            String sectionId = mobileOrderSection.getSectionId();
            n nVar = new n(mobileOrderSection.getSectionName(), this.resourceWrapper.getAccessibilityNumbersOfRestaurants(mobileOrderSection.getSectionName(), mobileOrderSection.getLocations().size(), i2, listBuildSectionsToShow.size()), i2 == 0, getHeaderCount(mobileOrderSection), (Integer) null, (i0) null, this.resourceWrapper.getHeadingIcon(mobileOrderSection.getSectionId()), i0.m(this.resourceWrapper.mo159getHeadingColorvNxB06k(Intrinsics.areEqual(sectionId, LocalListSection.UNAVAILABLE.getId()) ? this.copyProvider.getGetUnavailableSectionColor() : Intrinsics.areEqual(sectionId, LocalListSection.OTHER_LOCATIONS.getId()) ? this.copyProvider.getGetOtherLocationsSectionColor() : this.copyProvider.getSectionColor(mobileOrderSection.getSectionId()))), 48, (DefaultConstructorMarker) null);
            MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
            List<MobileOrderLocation> locations = mobileOrderSection.getLocations();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(locations, i));
            Iterator<T> it = locations.iterator();
            while (it.hasNext()) {
                arrayList2.add(y.e(((MobileOrderLocation) it.next()).getLocationId()));
            }
            MobileOrderMediaGallery mediaGalleryImages = mobileOrderCopyProvider.getMediaGalleryImages(arrayList2);
            List<MobileOrderLocation> locations2 = mobileOrderSection.getLocations();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(locations2, i));
            for (MobileOrderLocation mobileOrderLocation : locations2) {
                String locationId = mobileOrderLocation.getLocationId();
                String imageUrl = mobileOrderLocation.getImageUrl();
                int locationCardImagePlaceHolder = this.resourceWrapper.getLocationCardImagePlaceHolder();
                String accessibilityImageMediaStory = this.resourceWrapper.getAccessibilityImageMediaStory(mobileOrderLocation.getLocationName());
                String locationName = mobileOrderLocation.getLocationName();
                String ancestorLandOrResortName = mobileOrderLocation.getAncestorLandOrResortName();
                l0 l0VarBuildLocationStatusModel = buildLocationStatusModel(mobileOrderLocation, mobileOrderFilterId);
                LocationMediaStoryModel locationMediaStoryModelBuildMediaStory = buildMediaStory(mediaGalleryImages, mobileOrderLocation);
                AvailabilityApiMedia media = mobileOrderLocation.getMedia();
                if (media != null) {
                    boolean zNeedsDefaultColor = AvailabilityApiMediaKt.needsDefaultColor(media);
                    HashMap<String, String> map = this.gatedLocationsAffiliations;
                    String strE = y.e(mobileOrderLocation.getLocationId());
                    AvailabilityApiLabel label3 = media.getLabel();
                    String text2 = label3 != null ? label3.getText() : null;
                    map.put(strE, text2 == null ? EMPTY_STRING : text2);
                    AvailabilityApiLabel label4 = media.getLabel();
                    String str = (label4 == null || (text = label4.getText()) == null) ? EMPTY_STRING : text;
                    String str2 = (zNeedsDefaultColor || (label = media.getLabel()) == null || (textColor = label.getTextColor()) == null) ? UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_SECONDARY : textColor;
                    AvailabilityApiLabel label5 = media.getLabel();
                    d uiModel = AvailabilityApiIconKt.toUiModel(label5 != null ? label5.getIcon() : null, UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_SECONDARY, zNeedsDefaultColor);
                    String str3 = (zNeedsDefaultColor || (label2 = media.getLabel()) == null || (backgroundColor = label2.getBackgroundColor()) == null) ? UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_PRIMARY : backgroundColor;
                    AvailabilityApiHighlight highlight = media.getHighlight();
                    eVar = new com.disney.wdpro.fnb.commons.compose.ui.components.location.e(str, str2, uiModel, str3, AvailabilityApiIconKt.toUiModel(highlight != null ? highlight.getIcon() : null, UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_PRIMARY, zNeedsDefaultColor));
                } else {
                    eVar = null;
                }
                arrayList3.add(new MobileOrderLocationCardModel(new k0(locationId, imageUrl, locationCardImagePlaceHolder, accessibilityImageMediaStory, locationName, ancestorLandOrResortName, l0VarBuildLocationStatusModel, locationMediaStoryModelBuildMediaStory, eVar), buildArrivalWindowCard(mobileOrderLocation, mobileOrderFilterId)));
                listBuildSectionsToShow = listBuildSectionsToShow;
            }
            List<MobileOrderSection> list2 = listBuildSectionsToShow;
            String sectionId2 = mobileOrderSection.getSectionId();
            List<MobileOrderLocationCardModel> listSortLocations = sortLocations(arrayList3, mobileOrderSection.getSectionId());
            String emptySectionMessage = this.copyProvider.getEmptySectionMessage();
            if (emptySectionMessage == null) {
                emptySectionMessage = this.resourceWrapper.getEmptySectionMessage();
            }
            arrayList.add(new MobileOrderListSectionModel(sectionId2, nVar, listSortLocations, emptySectionMessage));
            i2 = i3;
            listBuildSectionsToShow = list2;
            i = 10;
        }
        return arrayList;
    }

    private final String buildNextArrivalWindowText(List<AvailabilityApiArrivalWindow> arrivalWindows) {
        while (true) {
            String textNow = EMPTY_STRING;
            for (AvailabilityApiArrivalWindow availabilityApiArrivalWindow : arrivalWindows) {
                Date arrivalWindowTimestampToDate = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(availabilityApiArrivalWindow.getEndDateTime(), this.oppTimeFormatter);
                if (arrivalWindowTimestampToDate != null ? AvailabilityApiArrivalWindowExtKt.isAvailableNow(availabilityApiArrivalWindow, this.oppTimeFormatter) : false) {
                    textNow = this.oppTimeFormatter.getTextNow();
                    Intrinsics.checkNotNull(textNow);
                } else {
                    Date arrivalWindowTimestampToDate2 = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(availabilityApiArrivalWindow.getStartDateTime(), this.oppTimeFormatter);
                    long destinationTimeInMillis = this.oppTimeFormatter.getDestinationTimeInMillis();
                    long time = arrivalWindowTimestampToDate2.getTime() - destinationTimeInMillis;
                    long time2 = arrivalWindowTimestampToDate.getTime() - destinationTimeInMillis;
                    if (time >= 0 && time2 >= 0) {
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        textNow = buildIntervalTimeInMinutesOrHours(timeUnit.toMinutes(time), timeUnit.toMinutes(time2));
                    }
                }
            }
            return textNow;
        }
    }

    private final String buildRestaurantHoursText(MobileOrderLocation location) {
        return this.utils.getLocationOperatingTimes(location.getFinderItem());
    }

    private final List<MobileOrderSection> buildSectionsToShow(List<MobileOrderLocation> locationsFiltered) {
        Collection collectionValues;
        List<MobileOrderSection> list;
        MobileOrderSection mobileOrderSection;
        MobileOrderSection mobileOrderSection2;
        MobileOrderSection mobileOrderSection3;
        Map<String, MobileOrderSection> mapSectionsCopy = getMapSectionsCopy();
        Map mutableMap = mapSectionsCopy != null ? MapsKt.toMutableMap(mapSectionsCopy) : null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : locationsFiltered) {
            MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) obj;
            if (mobileOrderLocation.getArrivalWindows().isEmpty() || mobileOrderLocation.getClosed() || mobileOrderLocation.getClosedForRefurbishment()) {
                arrayList2.add(obj);
            } else {
                arrayList.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.component1();
        List<MobileOrderLocation> list3 = (List) pair.component2();
        if (mutableMap != null && (mobileOrderSection3 = (MobileOrderSection) mutableMap.get(LocalListSection.UNAVAILABLE.getId())) != null) {
            mobileOrderSection3.setLocations(list3);
        }
        if (list3.isEmpty() && mutableMap != null) {
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            if (((MobileOrderLocation) obj2).getAncestorId().length() == 0) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        Pair pair2 = new Pair(arrayList3, arrayList4);
        List<MobileOrderLocation> list4 = (List) pair2.component1();
        List list5 = (List) pair2.component2();
        if (mutableMap != null && (mobileOrderSection2 = (MobileOrderSection) mutableMap.get(LocalListSection.OTHER_LOCATIONS.getId())) != null) {
            mobileOrderSection2.setLocations(list4);
        }
        if (list4.isEmpty() && mutableMap != null) {
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : list5) {
            String ancestorId = ((MobileOrderLocation) obj3).getAncestorId();
            Object arrayList5 = linkedHashMap.get(ancestorId);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(ancestorId, arrayList5);
            }
            ((List) arrayList5).add(obj3);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List<MobileOrderLocation> list6 = (List) entry.getValue();
            if (mutableMap != null && (mobileOrderSection = (MobileOrderSection) mutableMap.get(str)) != null) {
                mobileOrderSection.setLocations(list6);
            }
        }
        return (mutableMap == null || (collectionValues = mutableMap.values()) == null || (list = CollectionsKt.toList(collectionValues)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final Object cleanUpTimeInHours(double hours) {
        int i = (int) hours;
        return hours - ((double) i) == 0.0d ? Integer.valueOf(i) : Double.valueOf(hours);
    }

    private final MobileOrderSection firstAndRemove(List<MobileOrderSection> list, final String str) {
        for (Object obj : list) {
            if (Intrinsics.areEqual(((MobileOrderSection) obj).getSectionId(), str)) {
                MobileOrderSection mobileOrderSection = (MobileOrderSection) obj;
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.b
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(FetchHomeLocationsUseCaseImpl.firstAndRemove$lambda$1(str, (MobileOrderSection) obj2));
                    }
                };
                list.removeIf(new Predicate() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.c
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return FetchHomeLocationsUseCaseImpl.firstAndRemove$lambda$2(function1, obj2);
                    }
                });
                return mobileOrderSection;
            }
        }
        obj = null;
        MobileOrderSection mobileOrderSection2 = (MobileOrderSection) obj;
        final Function1 function2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.b
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(FetchHomeLocationsUseCaseImpl.firstAndRemove$lambda$1(str, (MobileOrderSection) obj2));
            }
        };
        list.removeIf(new Predicate() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return FetchHomeLocationsUseCaseImpl.firstAndRemove$lambda$2(function2, obj2);
            }
        });
        return mobileOrderSection2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean firstAndRemove$lambda$1(String str, MobileOrderSection mobileOrderSection) {
        Intrinsics.checkNotNullParameter(mobileOrderSection, "it");
        return Intrinsics.areEqual(mobileOrderSection.getSectionId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean firstAndRemove$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final String formatArrivalWindowTime(String timeStamp) {
        OppTimeFormatter oppTimeFormatter = this.oppTimeFormatter;
        String date = oppTimeFormatter.formatDate(timeStamp, oppTimeFormatter.getFullDateTimeFormatterForDestination(), this.oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination());
        Intrinsics.checkNotNullExpressionValue(date, "formatDate(...)");
        return date;
    }

    private final Function1<String, Unit> getDirectionsActionListener() {
        if (this.oppConfiguration.isGetDirectionsFeatureEnabled()) {
            return new C00321(this.listener);
        }
        return null;
    }

    private final List<MobileOrderLocation> getFilteredList(List<MobileOrderLocation> listMobileOrderLocations) {
        return this.filterLocationsUseCase.availableNowFilter(this.filterLocationsUseCase.themeParksAndResortsFilter(listMobileOrderLocations));
    }

    private final String getHeaderCount(MobileOrderSection section) {
        if (!this.utils.isAncestorALocation(section.getSectionId()) && !Intrinsics.areEqual(section.getSectionId(), LocalListSection.UNAVAILABLE.getId()) && !Intrinsics.areEqual(section.getSectionId(), LocalListSection.OTHER_LOCATIONS.getId())) {
            return null;
        }
        int size = section.getLocations().size();
        String sectionNumberOfLocations = this.copyProvider.getSectionNumberOfLocations(size);
        return sectionNumberOfLocations == null ? this.resourceWrapper.getLocationsCount(size) : sectionNumberOfLocations;
    }

    private final String getLocationDistance(x finderItem) {
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult = this.onPropertyResult;
        int iE = u.e(onPropertyResult != null ? onPropertyResult.getLocation() : null, finderItem.getLatitude(), finderItem.getLongitude(), this.resourceWrapper.getProximityFeetRoundUpMultiple());
        if (iE <= this.copyProvider.getProximityFeetUnitThreshold()) {
            this.distancesMap.put(finderItem.getId(), Double.valueOf(iE));
            return this.copyProvider.getDistanceInFeet(iE);
        }
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult2 = this.onPropertyResult;
        double d = u.d(onPropertyResult2 != null ? onPropertyResult2.getLocation() : null, finderItem.getLatitude(), finderItem.getLongitude(), 1);
        this.distancesMap.put(finderItem.getId(), Double.valueOf(((double) MILE_IN_FOOT) * d));
        return this.copyProvider.getDistanceInMiles(String.valueOf(d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map<java.lang.String, com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderSection>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v9 */
    private final Map<String, MobileOrderSection> getMapSectionsCopy() {
        ?? linkedHashMap;
        List<MobileOrderFilter> locationsAndResortsFiltersEnabled = this.filtersRepository.getLocationsAndResortsFiltersEnabled();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(locationsAndResortsFiltersEnabled, 10));
        Iterator it = locationsAndResortsFiltersEnabled.iterator();
        while (it.hasNext()) {
            arrayList.add(((MobileOrderFilter) it.next()).getId());
        }
        if (arrayList.isEmpty()) {
            linkedHashMap = this.mapSections;
        } else {
            Map<String, MobileOrderSection> map = this.mapSections;
            if (map != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, MobileOrderSection> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (arrayList.contains(key) || Intrinsics.areEqual(key, LocalListSection.UNAVAILABLE.getId())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = 0;
            }
        }
        if (linkedHashMap == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList2.add(TuplesKt.to(entry2.getKey(), MobileOrderSection.copy$default((MobileOrderSection) entry2.getValue(), null, null, CollectionsKt.emptyList(), 3, null)));
        }
        return MapsKt.toMap(arrayList2);
    }

    private final List<MobileOrderLocationCardModel> sortLocations(List<MobileOrderLocationCardModel> locations, String sectionId) {
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult;
        return (this.filtersRepository.getHeaderToggleEnabled().getMobileOrderFilterId() != MobileOrderFilterId.AS_SOON_AS_POSSIBLE || (onPropertyResult = this.onPropertyResult) == null || !onPropertyResult.isOnProperty() || Intrinsics.areEqual(sectionId, LocalListSection.UNAVAILABLE.getId())) ? locations : CollectionsKt.sortedWith(locations, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$sortLocations$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) this.this$0.distancesMap.get(((MobileOrderLocationCardModel) t).getLocationDetailCardModel().b()), (Double) this.this$0.distancesMap.get(((MobileOrderLocationCardModel) t2).getLocationDetailCardModel().b()));
            }
        });
    }

    private final void sortMapSections() {
        List<MobileOrderSection> listEmptyList;
        Collection<MobileOrderSection> collectionValues;
        Map<String, MobileOrderSection> map = this.mapSections;
        if (map == null || (collectionValues = map.values()) == null || (listEmptyList = CollectionsKt.toList(collectionValues)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult = this.onPropertyResult;
        List<MobileOrderSection> listSortOffPropertySections = (onPropertyResult == null || !onPropertyResult.isOnProperty()) ? sortOffPropertySections(listEmptyList) : sortOnPropertySections(listEmptyList);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSortOffPropertySections, 10)), 16));
        for (Object obj : listSortOffPropertySections) {
            linkedHashMap.put(((MobileOrderSection) obj).getSectionId(), obj);
        }
        this.mapSections = linkedHashMap;
    }

    private final List<MobileOrderSection> sortOffPropertySections(List<MobileOrderSection> sections) {
        List<MobileOrderSection> mutableList = CollectionsKt.toMutableList(sections);
        MobileOrderSection mobileOrderSectionFirstAndRemove = firstAndRemove(mutableList, LocalListSection.OTHER_LOCATIONS.getId());
        MobileOrderSection mobileOrderSectionFirstAndRemove2 = firstAndRemove(mutableList, LocalListSection.UNAVAILABLE.getId());
        List<String> restaurantListSectionsOrderIndexList = this.oppConfiguration.getRestaurantListSectionsOrderIndexList();
        Intrinsics.checkNotNullExpressionValue(restaurantListSectionsOrderIndexList, "getRestaurantListSectionsOrderIndexList(...)");
        return sortSectionsWithProvidedOrder(restaurantListSectionsOrderIndexList, mutableList, mobileOrderSectionFirstAndRemove, mobileOrderSectionFirstAndRemove2);
    }

    private final List<MobileOrderSection> sortOnPropertySections(List<MobileOrderSection> sections) {
        List<MobileOrderSection> mutableList = CollectionsKt.toMutableList(sections);
        MobileOrderSection mobileOrderSectionFirstAndRemove = firstAndRemove(mutableList, LocalListSection.OTHER_LOCATIONS.getId());
        MobileOrderSection mobileOrderSectionFirstAndRemove2 = firstAndRemove(mutableList, LocalListSection.UNAVAILABLE.getId());
        List listSortedWith = CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$sortOnPropertySections$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                MobileOrderSection mobileOrderSection = (MobileOrderSection) t;
                IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult = this.this$0.onPropertyResult;
                Integer numValueOf = Integer.valueOf(mobileOrderSection.getDistanceToUserInMeters(onPropertyResult != null ? onPropertyResult.getLocation() : null));
                MobileOrderSection mobileOrderSection2 = (MobileOrderSection) t2;
                IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult2 = this.this$0.onPropertyResult;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(mobileOrderSection2.getDistanceToUserInMeters(onPropertyResult2 != null ? onPropertyResult2.getLocation() : null)));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(((MobileOrderSection) it.next()).getSectionId());
        }
        return sortSectionsWithProvidedOrder(arrayList, mutableList, mobileOrderSectionFirstAndRemove, mobileOrderSectionFirstAndRemove2);
    }

    private final List<MobileOrderSection> sortSectionList(List<MobileOrderSection> sections) {
        return CollectionsKt.sortedWith(sections, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl$sortSectionList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                RegexOption regexOption = RegexOption.IGNORE_CASE;
                String strReplace = new Regex(UseCaseConstantsKt.FINDER_LIST_SORTER_REGEX, regexOption).replace(((MobileOrderSection) t).getSectionName(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                Locale locale = Locale.ROOT;
                String lowerCase = strReplace.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String strI = y.i(StringsKt.trim(lowerCase).toString());
                String lowerCase2 = new Regex(UseCaseConstantsKt.FINDER_LIST_SORTER_REGEX, regexOption).replace(((MobileOrderSection) t2).getSectionName(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(strI, y.i(StringsKt.trim(lowerCase2).toString()));
            }
        });
    }

    private final List<MobileOrderSection> sortSectionsWithProvidedOrder(List<String> order, List<MobileOrderSection> sections, MobileOrderSection otherLocationsSection, MobileOrderSection unavailableSection) {
        ArrayList arrayList = new ArrayList();
        List<MobileOrderSection> mutableList = CollectionsKt.toMutableList(sections);
        Iterator<T> it = order.iterator();
        while (it.hasNext()) {
            MobileOrderSection mobileOrderSectionFirstAndRemove = firstAndRemove(mutableList, (String) it.next());
            if (mobileOrderSectionFirstAndRemove != null) {
                arrayList.add(mobileOrderSectionFirstAndRemove);
            }
        }
        arrayList.addAll(sortSectionList(mutableList));
        if (otherLocationsSection != null) {
            arrayList.add(otherLocationsSection);
        }
        if (unavailableSection != null) {
            arrayList.add(unavailableSection);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @Nullable
    public Object applyNearbyFilterIfEnabled(@NotNull List<MobileOrderListSectionModel> list, @NotNull Continuation<? super List<MobileOrderListSectionModel>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objNearbyFilter = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objNearbyFilter);
            FilterLocationsUseCase filterLocationsUseCase = this.filterLocationsUseCase;
            List<MobileOrderLocation> list2 = this.filteredMobileOrderLocations;
            anonymousClass1.L$0 = list;
            anonymousClass1.label = 1;
            objNearbyFilter = filterLocationsUseCase.nearbyFilter(list2, anonymousClass1);
            if (objNearbyFilter == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objNearbyFilter);
        }
        FilterLocationsUseCaseImpl.NearbyFilterResult nearbyFilterResult = (FilterLocationsUseCaseImpl.NearbyFilterResult) objNearbyFilter;
        if (!nearbyFilterResult.getApplied()) {
            return list;
        }
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResultIsGuestOnPropertyResult = nearbyFilterResult.isGuestOnPropertyResult();
        if (onPropertyResultIsGuestOnPropertyResult != null) {
            this.onPropertyResult = onPropertyResultIsGuestOnPropertyResult;
            sortMapSections();
        }
        this.filteredMobileOrderLocations = nearbyFilterResult.getLocationList();
        return buildMobileSectionsModels();
    }

    @NotNull
    public final z buildArrivalWindowCard(@NotNull MobileOrderLocation location, @NotNull MobileOrderFilterId filterId) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        boolean zHasAvailability = location.hasAvailability();
        if (location.getClosedForRefurbishment()) {
            return z.a.INSTANCE;
        }
        if (location.getClosed() || !zHasAvailability) {
            int iN = y.n(this.copyProvider.getUnavailableSectionItemIcon(), this.resourceWrapper.getArrivalWindowsNotAvailableAlertIcon());
            String unavailableSectionItemCopy = this.copyProvider.getUnavailableSectionItemCopy();
            if (unavailableSectionItemCopy == null) {
                unavailableSectionItemCopy = this.resourceWrapper.getUnavailableText();
            }
            return new z.e(iN, unavailableSectionItemCopy);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[filterId.ordinal()];
        String str = EMPTY_STRING;
        if (i != 1) {
            String id = location.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            List<AvailabilityApiArrivalWindow> arrivalWindows = location.getArrivalWindows();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrivalWindows, 10)), 16));
            for (AvailabilityApiArrivalWindow availabilityApiArrivalWindow : arrivalWindows) {
                String id2 = availabilityApiArrivalWindow.getId();
                if (id2 == null) {
                    id2 = EMPTY_STRING;
                }
                String strBuildArrivalWindowDisplayText = buildArrivalWindowDisplayText(availabilityApiArrivalWindow);
                String startDateTime = availabilityApiArrivalWindow.getStartDateTime();
                if (startDateTime == null) {
                    startDateTime = EMPTY_STRING;
                }
                Pair pair = TuplesKt.to(id2, new Pair(strBuildArrivalWindowDisplayText, startDateTime));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return new z.c(id, linkedHashMap, (String) null, 4, (DefaultConstructorMarker) null);
        }
        AvailabilityApiArrivalWindow availabilityApiArrivalWindow2 = (AvailabilityApiArrivalWindow) CollectionsKt.first(location.getArrivalWindows());
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult = this.onPropertyResult;
        if (onPropertyResult != null && onPropertyResult.isOnProperty()) {
            int iN2 = y.n(this.copyProvider.getRestaurantListMapIcon(), MAP_ICON_CODE);
            String locationDistance = getLocationDistance(location.getFinderItem());
            String asapOrderFoodCTA = this.copyProvider.getAsapOrderFoodCTA();
            String id3 = location.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
            String id4 = availabilityApiArrivalWindow2.getId();
            String str2 = id4 == null ? EMPTY_STRING : id4;
            String startDateTime2 = availabilityApiArrivalWindow2.getStartDateTime();
            return new z.b(id3, str2, startDateTime2 == null ? EMPTY_STRING : startDateTime2, iN2, getDirectionsActionListener(), locationDistance, asapOrderFoodCTA);
        }
        String asapOrderFoodCTA2 = this.copyProvider.getAsapOrderFoodCTA();
        String id5 = location.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
        String id6 = availabilityApiArrivalWindow2.getId();
        if (id6 == null) {
            id6 = EMPTY_STRING;
        }
        String startDateTime3 = availabilityApiArrivalWindow2.getStartDateTime();
        if (startDateTime3 != null) {
            str = startDateTime3;
        }
        return new z.d(id5, id6, str, asapOrderFoodCTA2);
    }

    @NotNull
    public final String buildIntervalTimeInMinutesOrHours(long startTimeInMinutes, long endTimeInMinutes) {
        Pair pair;
        if (startTimeInMinutes < 120) {
            pair = new Pair(new Pair(Long.valueOf(startTimeInMinutes), Long.valueOf(endTimeInMinutes)), this.copyProvider.getNextArrivalTimeMinutesUnit());
        } else {
            pair = new Pair(new Pair(cleanUpTimeInHours(o.b(startTimeInMinutes / HOUR_IN_MINUTES, 1)), cleanUpTimeInHours(o.b(endTimeInMinutes / HOUR_IN_MINUTES, 1))), this.copyProvider.getNextArrivalTimeHoursUnit());
        }
        Pair pair2 = (Pair) pair.component1();
        return this.resourceWrapper.nextArrivalTimeWindowText(String.valueOf(pair2.getFirst()), String.valueOf(pair2.getSecond()), (String) pair.component2());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @NotNull
    public List<String> getAnalyticsAffiliationsValue() {
        Collection<String> collectionValues = this.gatedLocationsAffiliations.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List listFilterNotNull = CollectionsKt.filterNotNull(CollectionsKt.toSet(collectionValues));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @Nullable
    public x getFinderItem(@Nullable String id) {
        Object next;
        Iterator<T> it = getMobileOrderLocations().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(id, ((MobileOrderLocation) next).getFinderItem().getId()));
        MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) next;
        if (mobileOrderLocation != null) {
            return mobileOrderLocation.getFinderItem();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @Nullable
    public Object getList(@NotNull LocationCardActionListener locationCardActionListener, boolean z, @NotNull Continuation<? super MobileOrderListSectionResponse> continuation) {
        C00331 c00331;
        Object onPropertyResult;
        boolean z2;
        Ref.BooleanRef booleanRef;
        LocationCardActionListener locationCardActionListener2;
        boolean z3;
        MobileOrderAvailabilityResponse mobileOrderAvailabilityResponse;
        Object allLocationWithNoArrivalWindows;
        FetchHomeLocationsUseCaseImpl fetchHomeLocationsUseCaseImpl;
        MobileOrderAvailabilityResponse mobileOrderAvailabilityResponse2;
        FetchHomeLocationsUseCaseImpl fetchHomeLocationsUseCaseImpl2;
        List<MobileOrderLocation> listEmptyList;
        e eVarBuildDefaultErrorModel;
        if (continuation instanceof C00331) {
            c00331 = (C00331) continuation;
            int i = c00331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00331.label = i - Integer.MIN_VALUE;
            } else {
                c00331 = new C00331(continuation);
            }
        } else {
            c00331 = new C00331(continuation);
        }
        Object obj = c00331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00331.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.listener = locationCardActionListener;
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            IsGuestOnPropertyUseCase isGuestOnPropertyUseCase = this.isGuestOnPropertyUseCase;
            c00331.L$0 = SpillingKt.nullOutSpilledVariable(locationCardActionListener);
            c00331.L$1 = booleanRef2;
            c00331.Z$0 = z;
            c00331.label = 1;
            onPropertyResult = isGuestOnPropertyUseCase.getOnPropertyResult(c00331);
            if (onPropertyResult != coroutine_suspended) {
                z2 = z;
                booleanRef = booleanRef2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            boolean z4 = c00331.Z$0;
            Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) c00331.L$1;
            LocationCardActionListener locationCardActionListener3 = (LocationCardActionListener) c00331.L$0;
            ResultKt.throwOnFailure(obj);
            booleanRef = booleanRef3;
            locationCardActionListener = locationCardActionListener3;
            onPropertyResult = obj;
            z2 = z4;
        } else {
            if (i2 == 2) {
                z3 = c00331.Z$0;
                booleanRef = (Ref.BooleanRef) c00331.L$1;
                locationCardActionListener2 = (LocationCardActionListener) c00331.L$0;
                ResultKt.throwOnFailure(obj);
                mobileOrderAvailabilityResponse = (MobileOrderAvailabilityResponse) obj;
                if (this.mapSections != null || booleanRef.element) {
                    MobileOrderLocationsRepository mobileOrderLocationsRepository = this.repository;
                    c00331.L$0 = SpillingKt.nullOutSpilledVariable(locationCardActionListener2);
                    c00331.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    c00331.L$2 = mobileOrderAvailabilityResponse;
                    c00331.L$3 = this;
                    c00331.L$4 = this;
                    c00331.Z$0 = z3;
                    c00331.label = 3;
                    allLocationWithNoArrivalWindows = mobileOrderLocationsRepository.getAllLocationWithNoArrivalWindows(c00331);
                    if (allLocationWithNoArrivalWindows != coroutine_suspended) {
                        fetchHomeLocationsUseCaseImpl = this;
                        mobileOrderAvailabilityResponse2 = mobileOrderAvailabilityResponse;
                        obj = allLocationWithNoArrivalWindows;
                        fetchHomeLocationsUseCaseImpl2 = fetchHomeLocationsUseCaseImpl;
                    }
                    return coroutine_suspended;
                }
                listEmptyList = CollectionsKt.emptyList();
                if (mobileOrderAvailabilityResponse.isSuccessful()) {
                    listEmptyList = mobileOrderAvailabilityResponse.getSuccessfulResponseModel();
                    eVarBuildDefaultErrorModel = null;
                } else {
                    eVarBuildDefaultErrorModel = buildDefaultErrorModel();
                }
                this.filteredMobileOrderLocations = getFilteredList(listEmptyList);
                return new MobileOrderListSectionResponse(buildMobileSectionsModels(), eVarBuildDefaultErrorModel);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fetchHomeLocationsUseCaseImpl2 = (FetchHomeLocationsUseCaseImpl) c00331.L$4;
            fetchHomeLocationsUseCaseImpl = (FetchHomeLocationsUseCaseImpl) c00331.L$3;
            mobileOrderAvailabilityResponse2 = (MobileOrderAvailabilityResponse) c00331.L$2;
            ResultKt.throwOnFailure(obj);
        }
        fetchHomeLocationsUseCaseImpl.mapSections = fetchHomeLocationsUseCaseImpl2.buildMapSections((List) obj);
        sortMapSections();
        mobileOrderAvailabilityResponse = mobileOrderAvailabilityResponse2;
        listEmptyList = CollectionsKt.emptyList();
        if (mobileOrderAvailabilityResponse.isSuccessful()) {
            listEmptyList = mobileOrderAvailabilityResponse.getSuccessfulResponseModel();
            eVarBuildDefaultErrorModel = null;
        } else {
            eVarBuildDefaultErrorModel = buildDefaultErrorModel();
        }
        this.filteredMobileOrderLocations = getFilteredList(listEmptyList);
        return new MobileOrderListSectionResponse(buildMobileSectionsModels(), eVarBuildDefaultErrorModel);
        IsGuestOnPropertyUseCase.OnPropertyResult onPropertyResult2 = (IsGuestOnPropertyUseCase.OnPropertyResult) onPropertyResult;
        booleanRef.element = onPropertyResult2.hasChanged(this.onPropertyResult);
        this.onPropertyResult = onPropertyResult2;
        MobileOrderLocationsRepository mobileOrderLocationsRepository2 = this.repository;
        boolean zIsScheduleForLaterToggleEnabled = true ^ this.filtersRepository.isScheduleForLaterToggleEnabled();
        c00331.L$0 = SpillingKt.nullOutSpilledVariable(locationCardActionListener);
        c00331.L$1 = booleanRef;
        c00331.Z$0 = z2;
        c00331.label = 2;
        Object list = mobileOrderLocationsRepository2.list(zIsScheduleForLaterToggleEnabled, z2, c00331);
        if (list != coroutine_suspended) {
            locationCardActionListener2 = locationCardActionListener;
            z3 = z2;
            obj = list;
            mobileOrderAvailabilityResponse = (MobileOrderAvailabilityResponse) obj;
            if (this.mapSections != null) {
            }
            MobileOrderLocationsRepository mobileOrderLocationsRepository3 = this.repository;
            c00331.L$0 = SpillingKt.nullOutSpilledVariable(locationCardActionListener2);
            c00331.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef);
            c00331.L$2 = mobileOrderAvailabilityResponse;
            c00331.L$3 = this;
            c00331.L$4 = this;
            c00331.Z$0 = z3;
            c00331.label = 3;
            allLocationWithNoArrivalWindows = mobileOrderLocationsRepository3.getAllLocationWithNoArrivalWindows(c00331);
            if (allLocationWithNoArrivalWindows != coroutine_suspended) {
                fetchHomeLocationsUseCaseImpl = this;
                mobileOrderAvailabilityResponse2 = mobileOrderAvailabilityResponse;
                obj = allLocationWithNoArrivalWindows;
                fetchHomeLocationsUseCaseImpl2 = fetchHomeLocationsUseCaseImpl;
                fetchHomeLocationsUseCaseImpl.mapSections = fetchHomeLocationsUseCaseImpl2.buildMapSections((List) obj);
                sortMapSections();
                mobileOrderAvailabilityResponse = mobileOrderAvailabilityResponse2;
                listEmptyList = CollectionsKt.emptyList();
                if (mobileOrderAvailabilityResponse.isSuccessful()) {
                    listEmptyList = mobileOrderAvailabilityResponse.getSuccessfulResponseModel();
                    eVarBuildDefaultErrorModel = null;
                } else {
                    eVarBuildDefaultErrorModel = buildDefaultErrorModel();
                }
                this.filteredMobileOrderLocations = getFilteredList(listEmptyList);
                return new MobileOrderListSectionResponse(buildMobileSectionsModels(), eVarBuildDefaultErrorModel);
            }
        }
        return coroutine_suspended;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @NotNull
    public Map<String, String> getMapOfAffiliations() {
        return this.gatedLocationsAffiliations;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @NotNull
    public List<MobileOrderLocation> getMobileOrderLocations() {
        return this.filteredMobileOrderLocations;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase
    @Nullable
    public Object updateListSort(@NotNull Continuation<? super List<MobileOrderListSectionModel>> continuation) {
        C00341 c00341;
        FetchHomeLocationsUseCaseImpl fetchHomeLocationsUseCaseImpl;
        if (continuation instanceof C00341) {
            c00341 = (C00341) continuation;
            int i = c00341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00341.label = i - Integer.MIN_VALUE;
            } else {
                c00341 = new C00341(continuation);
            }
        } else {
            c00341 = new C00341(continuation);
        }
        Object onPropertyResult = c00341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00341.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(onPropertyResult);
            IsGuestOnPropertyUseCase isGuestOnPropertyUseCase = this.isGuestOnPropertyUseCase;
            c00341.L$0 = this;
            c00341.label = 1;
            onPropertyResult = isGuestOnPropertyUseCase.getOnPropertyResult(c00341);
            if (onPropertyResult == coroutine_suspended) {
                return coroutine_suspended;
            }
            fetchHomeLocationsUseCaseImpl = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fetchHomeLocationsUseCaseImpl = (FetchHomeLocationsUseCaseImpl) c00341.L$0;
            ResultKt.throwOnFailure(onPropertyResult);
        }
        fetchHomeLocationsUseCaseImpl.onPropertyResult = (IsGuestOnPropertyUseCase.OnPropertyResult) onPropertyResult;
        sortMapSections();
        return buildMobileSectionsModels();
    }
}

package bl;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lbl/g;", "Lio/flutter/plugin/platform/PlatformViewFactory;", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "viewId", "", "args", "Lio/flutter/plugin/platform/PlatformView;", "create", "(Landroid/content/Context;ILjava/lang/Object;)Lio/flutter/plugin/platform/PlatformView;", "a", "Lio/flutter/plugin/common/BinaryMessenger;", "b", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class g extends PlatformViewFactory {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BinaryMessenger messenger;

    /* JADX INFO: renamed from: bl.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lbl/g$a;", "", "<init>", "()V", "args", "Lbl/a;", "a", "(Ljava/lang/Object;)Lbl/a;", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nNativeMapViewFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeMapViewFactory.kt\ncom/disney/native_map/NativeMapViewFactory$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1617#2,9:46\n1869#2:55\n1870#2:57\n1626#2:58\n1#3:56\n*S KotlinDebug\n*F\n+ 1 NativeMapViewFactory.kt\ncom/disney/native_map/NativeMapViewFactory$Companion\n*L\n29#1:46,9\n29#1:55\n29#1:57\n29#1:58\n29#1:56\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0058  */
        @NotNull
        public final NativeMapConfig a(@Nullable Object args) {
            NativeMapPin nativeMapPin;
            Map mapEmptyMap = args instanceof Map ? (Map) args : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj = mapEmptyMap.get("interactive");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object obj2 = mapEmptyMap.get("pins");
            List listEmptyList = obj2 instanceof List ? (List) obj2 : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listEmptyList) {
                Map map = obj3 instanceof Map ? (Map) obj3 : null;
                if (map == null) {
                    nativeMapPin = null;
                } else {
                    Object obj4 = map.get("pinId");
                    String str = obj4 instanceof String ? (String) obj4 : null;
                    if (str == null) {
                        nativeMapPin = null;
                    } else {
                        Object obj5 = map.get("latitude");
                        Number number = obj5 instanceof Number ? (Number) obj5 : null;
                        if (number != null) {
                            double dDoubleValue = number.doubleValue();
                            Object obj6 = map.get("longitude");
                            Number number2 = obj6 instanceof Number ? (Number) obj6 : null;
                            if (number2 != null) {
                                double dDoubleValue2 = number2.doubleValue();
                                Object obj7 = map.get(PassesResourceConstants.AffiliationConstants.NAME);
                                nativeMapPin = new NativeMapPin(str, dDoubleValue, dDoubleValue2, obj7 instanceof String ? (String) obj7 : null);
                            } else {
                                nativeMapPin = null;
                            }
                        } else {
                            nativeMapPin = null;
                        }
                    }
                }
                if (nativeMapPin != null) {
                    arrayList.add(nativeMapPin);
                }
            }
            return new NativeMapConfig(zBooleanValue, arrayList);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull BinaryMessenger binaryMessenger) {
        super(StandardMessageCodec.INSTANCE);
        Intrinsics.checkNotNullParameter(binaryMessenger, "messenger");
        this.messenger = binaryMessenger;
    }

    @NotNull
    public PlatformView create(@NotNull Context context, int viewId, @Nullable Object args) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new f(context, new MethodChannel(this.messenger, "native_map/" + viewId), INSTANCE.a(args));
    }
}

package com.disney.wdpro.tangram.util;

import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.tangram.TangramEngine;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.TabBean;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.core.service.TabDataManager;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0004*\u00020\u0007\u001a3\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\t*\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\t0\u000b2\b\u0010\f\u001a\u0004\u0018\u0001H\n¢\u0006\u0002\u0010\r\u001a9\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\t*\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\t0\u00102\b\u0010\f\u001a\u0004\u0018\u0001H\n2\u0006\u0010\u0011\u001a\u0002H\t¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"getTabs", "Lcom/disney/wdpro/tangram/config/model/TabBean;", "Lcom/disney/wdpro/tangram/TangramEngine;", "toHex", "", "", "md5", "Ljava/io/InputStream;", "safeGet", "V", "K", "", ConfigurationName.KEY, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "safePut", "", "", UIProperty.action_value, "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)V", "tangram_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TangramEngineHelperKt {
    public static final TabBean getTabs(TangramEngine tangramEngine) {
        RouteData router;
        RouteData router2;
        RouteData router3;
        Intrinsics.checkNotNullParameter(tangramEngine, "<this>");
        TabDataManager tabDataManager = (TabDataManager) tangramEngine.getService(TabDataManager.class);
        if (tabDataManager == null) {
            throw new RuntimeException("Must register TabDataManager first");
        }
        StyleDataManager styleDataManager = (StyleDataManager) tangramEngine.getService(StyleDataManager.class);
        if (styleDataManager == null) {
            throw new RuntimeException("Must register StyleDataManager first");
        }
        TabBean tab = tabDataManager.getTab();
        List<SegmentBean> segmentsList = tab.getSegmentsList();
        if (segmentsList != null) {
            for (SegmentBean segmentBean : segmentsList) {
                segmentBean.setSimpleStyle(styleDataManager.getStyle(segmentBean.getStyleId(), tab.getStyleId()));
                List<BaseData> items = segmentBean.getItems();
                if (items != null) {
                    int i = 0;
                    for (Object obj : items) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BaseData baseData = (BaseData) obj;
                        baseData.setSimpleStyle(styleDataManager.getStyle(baseData.getStyleId(), tab.getStyleId()));
                        if (i == 0) {
                            String string = SharedPreferenceUtility.getString(tangramEngine.getContext(), "local_tab_router_for_home", "");
                            Intrinsics.checkNotNull(string);
                            if (string.length() > 0 && (router3 = baseData.getRouter()) != null) {
                                router3.setOriginalPath(string);
                            }
                        }
                        if (i == 1) {
                            String string2 = SharedPreferenceUtility.getString(tangramEngine.getContext(), "local_tab_router_for_mall", "");
                            Intrinsics.checkNotNull(string2);
                            if (string2.length() > 0 && (router2 = baseData.getRouter()) != null) {
                                router2.setOriginalPath(string2);
                            }
                        }
                        if (i == 4) {
                            String string3 = SharedPreferenceUtility.getString(tangramEngine.getContext(), "local_tab_router_for_my_center", "");
                            Intrinsics.checkNotNull(string3);
                            if (string3.length() > 0 && (router = baseData.getRouter()) != null) {
                                router.setOriginalPath(string3);
                            }
                        }
                        i = i2;
                    }
                }
            }
        }
        return tab;
    }

    public static final String md5(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteStreamsKt.copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        try {
            messageDigest.update(byteArrayOutputStream.toByteArray());
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            String hex = toHex(bArrDigest);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return hex;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public static final <K, V> V safeGet(Map<K, ? extends V> map, K k) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (k == null || !map.containsKey(k)) {
            return null;
        }
        return map.get(k);
    }

    public static final <K, V> void safePut(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (k == null) {
            return;
        }
        map.put(k, v);
    }

    public static final String toHex(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return ArraysKt.joinToString$default(bArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.tangram.util.TangramEngineHelperKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TangramEngineHelperKt.toHex$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toHex$lambda$2(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}

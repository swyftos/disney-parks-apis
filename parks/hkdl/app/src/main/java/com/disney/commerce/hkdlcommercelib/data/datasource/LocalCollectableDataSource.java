package com.disney.commerce.hkdlcommercelib.data.datasource;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableConfig;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableSection;
import com.disney.commerce.hkdlcommercelib.models.responses.Collectable;
import com.disney.commerce.hkdlcommercelib.models.responses.CollectablesSection;
import com.disney.commerce.hkdlcommercelib.models.responses.CollectablesUIConfigs;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalCollectableDataSource;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getCollectableConfig", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/CollectableConfig;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nLocalCollectableDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalCollectableDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/LocalCollectableDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1563#2:67\n1634#2,2:68\n1563#2:70\n1634#2,3:71\n1636#2:74\n*S KotlinDebug\n*F\n+ 1 LocalCollectableDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/LocalCollectableDataSource\n*L\n34#1:67\n34#1:68,2\n46#1:70\n46#1:71,3\n34#1:74\n*E\n"})
public final class LocalCollectableDataSource {
    public static final int $stable = 8;
    private final Context applicationContext;

    @Inject
    public LocalCollectableDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
    }

    public final CollectableConfig getCollectableConfig() throws Exception {
        String file = LocalFileUtils.INSTANCE.readFile(this.applicationContext, HKDLCommonResourceManager.ResourcePath.COLLECTABLES_UI_CONFIGS);
        if (file == null || StringsKt.isBlank(file)) {
            throw new IllegalArgumentException("Empty JSON");
        }
        try {
            Type type = new TypeToken<CollectablesUIConfigs>() { // from class: com.disney.commerce.hkdlcommercelib.data.datasource.LocalCollectableDataSource$getCollectableConfig$type$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(file, type) : GsonInstrumentation.fromJson(gsonCreate, file, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            List<CollectablesSection> sections = ((CollectablesUIConfigs) objFromJson).getSections();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sections, 10));
            for (CollectablesSection collectablesSection : sections) {
                String title = collectablesSection.getTitle();
                String cardImageUrl = collectablesSection.getCardImageUrl();
                String detailImageUrl = collectablesSection.getDetailImageUrl();
                String description = collectablesSection.getDescription();
                int displayOrder = collectablesSection.getDisplayOrder();
                boolean zIsVisible = collectablesSection.isVisible();
                boolean zIsAvailable = collectablesSection.isAvailable();
                String scope = collectablesSection.getScope();
                String actionLink = collectablesSection.getActionLink();
                boolean requestLogin = collectablesSection.getRequestLogin();
                List<Collectable> collectables = collectablesSection.getCollectables();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectables, 10));
                for (Collectable collectable : collectables) {
                    arrayList2.add(new com.disney.commerce.hkdlcommercelib.domain.entity.Collectable(collectable.getCollectableId(), collectable.getTitle(), collectable.getImageUrl(), collectable.getHowToCollect(), collectable.getDisplayOrder(), collectable.isVisible(), collectable.isAvailable(), collectable.getScope()));
                }
                arrayList.add(new CollectableSection(title, cardImageUrl, detailImageUrl, description, displayOrder, zIsVisible, zIsAvailable, scope, actionLink, requestLogin, arrayList2));
            }
            return new CollectableConfig(arrayList);
        } catch (Exception e) {
            e.getLocalizedMessage();
            throw e;
        }
    }
}

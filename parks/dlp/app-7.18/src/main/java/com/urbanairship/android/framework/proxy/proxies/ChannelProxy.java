package com.urbanairship.android.framework.proxy.proxies;

import com.urbanairship.android.framework.proxy.AttributeOperation;
import com.urbanairship.android.framework.proxy.AttributeOperationKt;
import com.urbanairship.android.framework.proxy.SubscriptionListOperation;
import com.urbanairship.android.framework.proxy.SubscriptionOperationKt;
import com.urbanairship.android.framework.proxy.TagGroupOperation;
import com.urbanairship.android.framework.proxy.TagGroupOperationKt;
import com.urbanairship.android.framework.proxy.TagOperation;
import com.urbanairship.android.framework.proxy.TagOperationKt;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.channel.AttributeEditor;
import com.urbanairship.channel.SubscriptionListEditor;
import com.urbanairship.channel.TagEditor;
import com.urbanairship.channel.TagGroupsEditor;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\u000f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00100\rJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\u0011\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\rJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\u0013\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00140\rJ\u0006\u0010\u0015\u001a\u00020\u0007J\b\u0010\u0016\u001a\u0004\u0018\u00010\tJ\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0018J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u001c\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/ChannelProxy;", "", "channelProvider", "Lkotlin/Function0;", "Lcom/urbanairship/channel/AirshipChannel;", "(Lkotlin/jvm/functions/Function0;)V", "addTag", "", "tag", "", "editAttributes", "operations", "Lcom/urbanairship/json/JsonValue;", "", "Lcom/urbanairship/android/framework/proxy/AttributeOperation;", "editSubscriptionLists", "Lcom/urbanairship/android/framework/proxy/SubscriptionListOperation;", "editTagGroups", "Lcom/urbanairship/android/framework/proxy/TagGroupOperation;", "editTags", "Lcom/urbanairship/android/framework/proxy/TagOperation;", "enableChannelCreation", "getChannelId", "getSubscriptionLists", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTags", "removeTag", "waitForChannelId", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChannelProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/ChannelProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1549#2:103\n1620#2,3:104\n1855#2,2:107\n1549#2:109\n1620#2,3:110\n1855#2,2:113\n1549#2:115\n1620#2,3:116\n1855#2,2:119\n1549#2:121\n1620#2,3:122\n1855#2,2:125\n*S KotlinDebug\n*F\n+ 1 ChannelProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/ChannelProxy\n*L\n35#1:103\n35#1:104,3\n43#1:107,2\n58#1:109\n58#1:110,3\n66#1:113,2\n73#1:115\n73#1:116,3\n81#1:119,2\n88#1:121\n88#1:122,3\n96#1:125,2\n*E\n"})
public final class ChannelProxy {
    private final Function0 channelProvider;

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.ChannelProxy$getSubscriptionLists$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelProxy.this.getSubscriptionLists(this);
        }
    }

    public ChannelProxy(@NotNull Function0<? extends AirshipChannel> function0) {
        Intrinsics.checkNotNullParameter(function0, "channelProvider");
        this.channelProvider = function0;
    }

    public final void enableChannelCreation() {
        ((AirshipChannel) this.channelProvider.invoke()).enableChannelCreation();
    }

    @Nullable
    public final String getChannelId() {
        return ((AirshipChannel) this.channelProvider.invoke()).getId();
    }

    @Nullable
    public final Object waitForChannelId(@NotNull Continuation<? super String> continuation) {
        return FlowKt.first(FlowKt.filterNotNull(((AirshipChannel) this.channelProvider.invoke()).getChannelIdFlow()), continuation);
    }

    public final void addTag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((AirshipChannel) this.channelProvider.invoke()).editTags().addTag(tag).apply();
    }

    public final void removeTag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((AirshipChannel) this.channelProvider.invoke()).editTags().removeTag(tag).apply();
    }

    public final void editTags(@NotNull JsonValue operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        JsonList jsonListRequireList = operations.requireList();
        Intrinsics.checkNotNullExpressionValue(jsonListRequireList, "requireList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListRequireList, 10));
        Iterator it = jsonListRequireList.iterator();
        while (it.hasNext()) {
            JsonMap jsonMapRequireMap = ((JsonValue) it.next()).requireMap();
            Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
            arrayList.add(new TagOperation(jsonMapRequireMap));
        }
        editTags(arrayList);
    }

    public final void editTags(@NotNull List<TagOperation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        TagEditor tagEditorEditTags = ((AirshipChannel) this.channelProvider.invoke()).editTags();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            TagOperationKt.applyOperation((TagOperation) it.next(), tagEditorEditTags);
        }
        tagEditorEditTags.apply();
    }

    @NotNull
    public final Set<String> getTags() {
        return ((AirshipChannel) this.channelProvider.invoke()).getTags();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getSubscriptionLists(@NotNull Continuation<? super Set<String>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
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
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            AirshipChannel airshipChannel = (AirshipChannel) this.channelProvider.invoke();
            anonymousClass1.label = 1;
            obj = airshipChannel.fetchSubscriptionLists-IoAF18A(anonymousClass1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
        }
        ResultKt.throwOnFailure(obj);
        return obj;
    }

    public final void editSubscriptionLists(@NotNull JsonValue operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        JsonList jsonListRequireList = operations.requireList();
        Intrinsics.checkNotNullExpressionValue(jsonListRequireList, "requireList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListRequireList, 10));
        Iterator it = jsonListRequireList.iterator();
        while (it.hasNext()) {
            JsonMap jsonMapRequireMap = ((JsonValue) it.next()).requireMap();
            Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
            arrayList.add(new SubscriptionListOperation(jsonMapRequireMap));
        }
        editSubscriptionLists(arrayList);
    }

    public final void editSubscriptionLists(@NotNull List<SubscriptionListOperation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        SubscriptionListEditor subscriptionListEditorEditSubscriptionLists = ((AirshipChannel) this.channelProvider.invoke()).editSubscriptionLists();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            SubscriptionOperationKt.applyOperation((SubscriptionListOperation) it.next(), subscriptionListEditorEditSubscriptionLists);
        }
        subscriptionListEditorEditSubscriptionLists.apply();
    }

    public final void editTagGroups(@NotNull JsonValue operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        JsonList jsonListRequireList = operations.requireList();
        Intrinsics.checkNotNullExpressionValue(jsonListRequireList, "requireList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListRequireList, 10));
        Iterator it = jsonListRequireList.iterator();
        while (it.hasNext()) {
            JsonMap jsonMapRequireMap = ((JsonValue) it.next()).requireMap();
            Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
            arrayList.add(new TagGroupOperation(jsonMapRequireMap));
        }
        editTagGroups(arrayList);
    }

    public final void editTagGroups(@NotNull List<TagGroupOperation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        TagGroupsEditor tagGroupsEditorEditTagGroups = ((AirshipChannel) this.channelProvider.invoke()).editTagGroups();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            TagGroupOperationKt.applyOperation((TagGroupOperation) it.next(), tagGroupsEditorEditTagGroups);
        }
        tagGroupsEditorEditTagGroups.apply();
    }

    public final void editAttributes(@NotNull JsonValue operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        JsonList jsonListRequireList = operations.requireList();
        Intrinsics.checkNotNullExpressionValue(jsonListRequireList, "requireList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListRequireList, 10));
        Iterator it = jsonListRequireList.iterator();
        while (it.hasNext()) {
            JsonMap jsonMapRequireMap = ((JsonValue) it.next()).requireMap();
            Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
            arrayList.add(new AttributeOperation(jsonMapRequireMap));
        }
        editAttributes(arrayList);
    }

    public final void editAttributes(@NotNull List<AttributeOperation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        AttributeEditor attributeEditorEditAttributes = ((AirshipChannel) this.channelProvider.invoke()).editAttributes();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            AttributeOperationKt.applyOperation((AttributeOperation) it.next(), attributeEditorEditAttributes);
        }
        attributeEditorEditAttributes.apply();
    }
}

package com.urbanairship.android.framework.proxy.proxies;

import com.urbanairship.android.framework.proxy.AttributeOperation;
import com.urbanairship.android.framework.proxy.AttributeOperationKt;
import com.urbanairship.android.framework.proxy.ScopedSubscriptionListOperation;
import com.urbanairship.android.framework.proxy.ScopedSubscriptionOperationKt;
import com.urbanairship.android.framework.proxy.TagGroupOperation;
import com.urbanairship.android.framework.proxy.TagGroupOperationKt;
import com.urbanairship.channel.AttributeEditor;
import com.urbanairship.channel.TagGroupsEditor;
import com.urbanairship.contacts.Contact;
import com.urbanairship.contacts.Scope;
import com.urbanairship.contacts.ScopedSubscriptionListEditor;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\f\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\nJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\u000e\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000f0\nJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/ContactProxy;", "", "contactProvider", "Lkotlin/Function0;", "Lcom/urbanairship/contacts/Contact;", "(Lkotlin/jvm/functions/Function0;)V", "editAttributes", "", "operations", "Lcom/urbanairship/json/JsonValue;", "", "Lcom/urbanairship/android/framework/proxy/AttributeOperation;", "editSubscriptionLists", "Lcom/urbanairship/android/framework/proxy/ScopedSubscriptionListOperation;", "editTagGroups", "Lcom/urbanairship/android/framework/proxy/TagGroupOperation;", "getNamedUserId", "", "getSubscriptionLists", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "identify", "namedUser", "notifyRemoteLogin", "reset", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/ContactProxy\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n453#2:83\n403#2:84\n1238#3,2:85\n1549#3:87\n1620#3,3:88\n1241#3:91\n1549#3:92\n1620#3,3:93\n1855#3,2:96\n1549#3:98\n1620#3,3:99\n1855#3,2:102\n1549#3:104\n1620#3,3:105\n1855#3,2:108\n*S KotlinDebug\n*F\n+ 1 ContactProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/ContactProxy\n*L\n28#1:83\n28#1:84\n28#1:85,2\n29#1:87\n29#1:88,3\n28#1:91\n38#1:92\n38#1:93,3\n46#1:96,2\n53#1:98\n53#1:99,3\n61#1:102,2\n68#1:104\n68#1:105,3\n76#1:108,2\n*E\n"})
public final class ContactProxy {
    private final Function0 contactProvider;

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.ContactProxy$getSubscriptionLists$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContactProxy.this.getSubscriptionLists(this);
        }
    }

    public ContactProxy(@NotNull Function0<? extends Contact> function0) {
        Intrinsics.checkNotNullParameter(function0, "contactProvider");
        this.contactProvider = function0;
    }

    public final void identify(@Nullable String namedUser) {
        if (namedUser == null || StringsKt.isBlank(namedUser)) {
            ((Contact) this.contactProvider.invoke()).reset();
        } else {
            ((Contact) this.contactProvider.invoke()).identify(namedUser);
        }
    }

    public final void reset() {
        ((Contact) this.contactProvider.invoke()).reset();
    }

    @Nullable
    public final String getNamedUserId() {
        return ((Contact) this.contactProvider.invoke()).getNamedUserId();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getSubscriptionLists(@NotNull Continuation<? super Map<String, ? extends List<String>>> continuation) {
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
            Contact contact = (Contact) this.contactProvider.invoke();
            anonymousClass1.label = 1;
            obj = contact.fetchSubscriptionLists-IoAF18A(anonymousClass1);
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
        Map map = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String string = ((Scope) it.next()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add(string);
            }
            linkedHashMap.put(key, arrayList);
        }
        return linkedHashMap;
    }

    public final void notifyRemoteLogin() {
        ((Contact) this.contactProvider.invoke()).notifyRemoteLogin();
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
            arrayList.add(new ScopedSubscriptionListOperation(jsonMapRequireMap));
        }
        editSubscriptionLists(arrayList);
    }

    public final void editSubscriptionLists(@NotNull List<ScopedSubscriptionListOperation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ScopedSubscriptionListEditor scopedSubscriptionListEditorEditSubscriptionLists = ((Contact) this.contactProvider.invoke()).editSubscriptionLists();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            ScopedSubscriptionOperationKt.applyOperation((ScopedSubscriptionListOperation) it.next(), scopedSubscriptionListEditorEditSubscriptionLists);
        }
        scopedSubscriptionListEditorEditSubscriptionLists.apply();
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
        TagGroupsEditor tagGroupsEditorEditTagGroups = ((Contact) this.contactProvider.invoke()).editTagGroups();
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
        AttributeEditor attributeEditorEditAttributes = ((Contact) this.contactProvider.invoke()).editAttributes();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            AttributeOperationKt.applyOperation((AttributeOperation) it.next(), attributeEditorEditAttributes);
        }
        attributeEditorEditAttributes.apply();
    }
}

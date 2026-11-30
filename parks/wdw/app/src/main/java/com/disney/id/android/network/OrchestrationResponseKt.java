package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.ProfileFieldError;
import com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt;
import com.disney.id.android.model.UpdateGuestResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¨\u0006\u0007"}, d2 = {"toProfileFieldErrors", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/error/ProfileFieldError;", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/UpdateGuestResponse;", "sentProfile", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrchestrationResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrchestrationResponse.kt\ncom/disney/id/android/network/OrchestrationResponseKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,245:1\n1869#2:246\n1870#2:248\n1617#2,9:249\n1869#2:258\n1870#2:260\n1626#2:261\n827#2:262\n855#2,2:263\n1563#2:265\n1634#2,3:266\n1#3:247\n1#3:259\n*S KotlinDebug\n*F\n+ 1 OrchestrationResponse.kt\ncom/disney/id/android/network/OrchestrationResponseKt\n*L\n130#1:246\n130#1:248\n149#1:249,9\n149#1:258\n149#1:260\n149#1:261\n162#1:262\n162#1:263,2\n162#1:265\n162#1:266,3\n149#1:259\n*E\n"})
public final class OrchestrationResponseKt {
    @NotNull
    public static final List<ProfileFieldError> toProfileFieldErrors(@NotNull OrchestrationResponse<UpdateGuestResponse> orchestrationResponse, @Nullable Object obj) {
        String inputName;
        ProfileFieldError profileFieldErrors$buildFieldError;
        LatestGCResponseError latestGCResponseError;
        Intrinsics.checkNotNullParameter(orchestrationResponse, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OrchestrationResponseExtensions extensions = orchestrationResponse.getExtensions();
        List<LatestGCResponseFieldError> errors = (extensions == null || (latestGCResponseError = extensions.getLatestGCResponseError()) == null) ? null : latestGCResponseError.getErrors();
        if (errors == null) {
            errors = CollectionsKt.emptyList();
        }
        for (LatestGCResponseFieldError latestGCResponseFieldError : errors) {
            String inputName2 = latestGCResponseFieldError.getInputName();
            if (inputName2 != null) {
                linkedHashMap.put(inputName2, latestGCResponseFieldError);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Error> errors2 = orchestrationResponse.getErrors();
        if (errors2 == null) {
            errors2 = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = errors2.iterator();
        while (it.hasNext()) {
            ErrorExtensions extensions2 = ((Error) it.next()).getExtensions();
            if (extensions2 == null || (inputName = extensions2.getInputName()) == null) {
                profileFieldErrors$buildFieldError = null;
            } else {
                linkedHashSet.add(inputName);
                profileFieldErrors$buildFieldError = toProfileFieldErrors$buildFieldError(linkedHashMap, obj, inputName, extensions2.getCode(), extensions2.getCategory());
            }
            if (profileFieldErrors$buildFieldError != null) {
                arrayList.add(profileFieldErrors$buildFieldError);
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (!linkedHashSet.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (String str : arrayList2) {
            Intrinsics.checkNotNull(str);
            arrayList3.add(toProfileFieldErrors$buildFieldError(linkedHashMap, obj, str, null, null));
        }
        return CollectionsKt.plus(arrayList, arrayList3);
    }

    private static final ProfileFieldError toProfileFieldErrors$buildFieldError(LinkedHashMap<String, LatestGCResponseFieldError> linkedHashMap, Object obj, String str, String str2, String str3) {
        String str4;
        String str5;
        LatestGCResponseErrorContent content;
        String text;
        LatestGCResponseFieldError latestGCResponseFieldError = linkedHashMap.get(str);
        String strProfileFieldKeyFromInputName = SetEditableProfileFieldExtensionsKt.profileFieldKeyFromInputName(str, obj);
        if (str2 != null) {
            str4 = str2;
        } else if (latestGCResponseFieldError != null) {
            str2 = latestGCResponseFieldError.getCode();
            str4 = str2;
        } else {
            str4 = null;
        }
        if (str3 != null) {
            str5 = str3;
        } else if (latestGCResponseFieldError != null) {
            str3 = latestGCResponseFieldError.getCategory();
            str5 = str3;
        } else {
            str5 = null;
        }
        return new ProfileFieldError(strProfileFieldKeyFromInputName, str, str4, str5, (latestGCResponseFieldError == null || (content = latestGCResponseFieldError.getContent()) == null || (text = content.getText()) == null || text.length() <= 0) ? null : text);
    }
}

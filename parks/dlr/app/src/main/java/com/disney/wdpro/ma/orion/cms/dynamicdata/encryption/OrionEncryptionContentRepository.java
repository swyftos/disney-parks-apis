package com.disney.wdpro.ma.orion.cms.dynamicdata.encryption;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSEncryptionDocument;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\tj\b\u0012\u0004\u0012\u00020\u0002`\nH\u0096@¢\u0006\u0002\u0010\u000bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSEncryptionDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionEncryptionScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEncryptionScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContentRepository\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n463#2:29\n413#2:30\n1252#3,4:31\n*S KotlinDebug\n*F\n+ 1 OrionEncryptionScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContentRepository\n*L\n21#1:29\n21#1:30\n21#1:31,4\n*E\n"})
public final class OrionEncryptionContentRepository implements MAScreenContentSuspendRepository<OrionEncryptionContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSEncryptionDocument> dynamicDataDao;

    @Inject
    public OrionEncryptionContentRepository(@NotNull MagicAccessDynamicData<OrionCMSEncryptionDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        this.dynamicDataDao = magicAccessDynamicData;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionEncryptionContent>> continuation) {
        Map mapEmptyMap;
        OrionCMSEncryptionDocument orionCMSEncryptionDocument = (OrionCMSEncryptionDocument) this.dynamicDataDao.getDocument();
        if (orionCMSEncryptionDocument == null) {
            return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataDao.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
        }
        Map<String, String> s = orionCMSEncryptionDocument.getS();
        if (s != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(s.size()));
            Iterator<T> it = s.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String str = (String) entry.getValue();
                if (str == null) {
                    str = "";
                }
                mapEmptyMap.put(key, str);
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        String sVersion = orionCMSEncryptionDocument.getSVersion();
        return new Result.Success(new OrionEncryptionContent(mapEmptyMap, sVersion != null ? sVersion : ""));
    }
}

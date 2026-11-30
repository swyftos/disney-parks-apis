package com.disney.wdpro.ma.das.cms.dynamicdata.detail;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainCommon;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDetails;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainExperienceType;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainFacets;
import com.disney.wdpro.ma.das.cms.dynamicdata.DetailsContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.ExperienceTypesContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.Review;
import com.disney.wdpro.ma.das.domain.common.DasGuestQualifierContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B-\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "dasMainDynamicData", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDocument;", "detailMainDynamicData", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/analytics/o;", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContentRepository\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n59#2,2:162\n61#2,3:165\n1#3:164\n*S KotlinDebug\n*F\n+ 1 DasDetailScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContentRepository\n*L\n52#1:162,2\n52#1:165,3\n*E\n"})
public final class DasDetailScreenContentRepository implements MAScreenContentRepository<DasDetailScreenContent> {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String DAS_EXPERIENCE_TYPE = "das";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> dasMainDynamicData;

    @NotNull
    private final MagicAccessDynamicData<DasDetailMainDocument> detailMainDynamicData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContentRepository$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "DAS_EXPERIENCE_TYPE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public DasDetailScreenContentRepository(@NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<DasDetailMainDocument> magicAccessDynamicData2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dasMainDynamicData");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "detailMainDynamicData");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dasMainDynamicData = magicAccessDynamicData;
        this.detailMainDynamicData = magicAccessDynamicData2;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0165 A[PHI: r6
  0x0165: PHI (r6v35 java.lang.String) = (r6v10 java.lang.String), (r6v37 java.lang.String) binds: [B:115:0x0173, B:108:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x0185 A[PHI: r6
  0x0185: PHI (r6v32 java.lang.String) = (r6v14 java.lang.String), (r6v34 java.lang.String) binds: [B:128:0x0194, B:121:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x01a7 A[PHI: r6
  0x01a7: PHI (r6v29 java.lang.String) = (r6v18 java.lang.String), (r6v31 java.lang.String) binds: [B:141:0x01b6, B:134:0x01a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f4 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x01fa A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:170:0x0202  */
    /* JADX WARN: Code duplicated, block: B:173:0x0208 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0210 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0215  */
    /* JADX WARN: Code duplicated, block: B:179:0x021c A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0221  */
    /* JADX WARN: Code duplicated, block: B:183:0x0228  */
    /* JADX WARN: Code duplicated, block: B:185:0x022c A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0234 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0239  */
    /* JADX WARN: Code duplicated, block: B:191:0x0240 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0245  */
    /* JADX WARN: Code duplicated, block: B:200:0x025a A[PHI: r3
  0x025a: PHI (r3v66 java.lang.String) = (r3v6 java.lang.String), (r3v68 java.lang.String) binds: [B:205:0x0269, B:198:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:201:0x025d A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0263 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0268  */
    /* JADX WARN: Code duplicated, block: B:206:0x026b  */
    /* JADX WARN: Code duplicated, block: B:213:0x027c A[PHI: r3
  0x027c: PHI (r3v63 java.lang.String) = (r3v10 java.lang.String), (r3v65 java.lang.String) binds: [B:218:0x028b, B:211:0x0279] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:214:0x027f A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0285 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x028a  */
    /* JADX WARN: Code duplicated, block: B:219:0x028d  */
    /* JADX WARN: Code duplicated, block: B:228:0x02a4 A[PHI: r3
  0x02a4: PHI (r3v59 java.lang.String) = (r3v14 java.lang.String), (r3v62 java.lang.String) binds: [B:235:0x02b9, B:226:0x02a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:229:0x02a7 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x02ad A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:236:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:245:0x02d2 A[PHI: r3
  0x02d2: PHI (r3v55 java.lang.String) = (r3v19 java.lang.String), (r3v58 java.lang.String) binds: [B:252:0x02e7, B:243:0x02cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:246:0x02d5 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x02db A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:253:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:262:0x0300 A[PHI: r3
  0x0300: PHI (r3v51 java.lang.String) = (r3v24 java.lang.String), (r3v54 java.lang.String) binds: [B:269:0x0315, B:260:0x02fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:263:0x0303 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0309 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0314  */
    /* JADX WARN: Code duplicated, block: B:270:0x0317  */
    /* JADX WARN: Code duplicated, block: B:279:0x032e A[PHI: r3
  0x032e: PHI (r3v47 java.lang.String) = (r3v29 java.lang.String), (r3v50 java.lang.String) binds: [B:286:0x0343, B:277:0x032b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:280:0x0331 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0337 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0342  */
    /* JADX WARN: Code duplicated, block: B:287:0x0345  */
    /* JADX WARN: Code duplicated, block: B:289:0x0349 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x034f A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x0356  */
    /* JADX WARN: Code duplicated, block: B:294:0x0359 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x035f A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0366 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x036c A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x0373 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0379 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:5:0x0010, B:9:0x0024, B:11:0x002e, B:14:0x0036, B:17:0x003d, B:19:0x0054, B:21:0x005a, B:23:0x0064, B:32:0x007e, B:34:0x0095, B:36:0x009b, B:43:0x00af, B:48:0x00ce, B:50:0x00d4, B:67:0x00fe, B:69:0x0104, B:80:0x011e, B:82:0x0124, B:88:0x0130, B:90:0x0136, B:100:0x014e, B:103:0x0153, B:105:0x0158, B:107:0x015e, B:118:0x0178, B:120:0x017e, B:131:0x019a, B:133:0x01a0, B:144:0x01bc, B:146:0x01c2, B:156:0x01dc, B:159:0x01e1, B:161:0x01e8, B:163:0x01ee, B:171:0x0203, B:173:0x0208, B:175:0x0210, B:177:0x0216, B:179:0x021c, B:181:0x0222, B:195:0x024d, B:197:0x0253, B:208:0x026f, B:210:0x0275, B:221:0x0291, B:223:0x0297, B:225:0x029d, B:238:0x02bf, B:240:0x02c5, B:242:0x02cb, B:255:0x02ed, B:257:0x02f3, B:259:0x02f9, B:272:0x031b, B:274:0x0321, B:276:0x0327, B:289:0x0349, B:291:0x034f, B:298:0x0366, B:300:0x036c, B:305:0x037e, B:307:0x0384, B:312:0x0390, B:314:0x0396, B:319:0x03a2, B:321:0x03a8, B:326:0x03b5, B:328:0x03bb, B:334:0x03ca, B:336:0x03d0, B:341:0x03dc, B:302:0x0373, B:304:0x0379, B:294:0x0359, B:296:0x035f, B:280:0x0331, B:282:0x0337, B:284:0x033d, B:263:0x0303, B:265:0x0309, B:267:0x030f, B:246:0x02d5, B:248:0x02db, B:250:0x02e1, B:229:0x02a7, B:231:0x02ad, B:233:0x02b3, B:214:0x027f, B:216:0x0285, B:201:0x025d, B:203:0x0263, B:185:0x022c, B:187:0x0234, B:189:0x023a, B:191:0x0240, B:193:0x0246, B:165:0x01f4, B:167:0x01fa, B:150:0x01cc, B:152:0x01d2, B:137:0x01aa, B:139:0x01b0, B:124:0x0188, B:126:0x018e, B:111:0x0167, B:113:0x016d, B:94:0x013f, B:96:0x0145, B:73:0x010d, B:75:0x0113, B:54:0x00dd, B:56:0x00e3, B:60:0x00ed, B:62:0x00f3, B:45:0x00b5, B:38:0x00a1, B:40:0x00a7, B:25:0x006a, B:27:0x0070, B:29:0x0076), top: B:345:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x038e  */
    /* JADX WARN: Code duplicated, block: B:318:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:325:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:332:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:340:0x03da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00db A[PHI: r8
  0x00db: PHI (r8v41 java.lang.String) = (r8v3 java.lang.String), (r8v5 java.lang.String), (r8v43 java.lang.String) binds: [B:58:0x00e9, B:64:0x00f9, B:51:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x010b A[PHI: r8
  0x010b: PHI (r8v38 java.lang.String) = (r8v11 java.lang.String), (r8v40 java.lang.String) binds: [B:77:0x0119, B:70:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013d A[PHI: r8
  0x013d: PHI (r8v33 java.lang.String) = (r8v15 java.lang.String), (r8v35 java.lang.String) binds: [B:98:0x014b, B:91:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public Result<DasDetailScreenContent> getScreenContent() {
        String experienceTypeTitle;
        ExperienceTypesContent.ExperienceTypeEntry das;
        String cancelButtonLabel;
        String arriveBetween;
        String str;
        DasDetailMainCommon common;
        String offerTimeLabel;
        String str2;
        String nonStandardDasTitle;
        String str3;
        String validOn;
        String str4;
        String validStarting;
        String str5;
        String allDay;
        String str6;
        String showTimeLabel;
        String str7;
        DetailsContent details;
        String locationButtonLabel;
        Review review;
        String partySectionTitle;
        Review review2;
        String partySectionTitleAccessibility;
        TextWithAccessibility accessibilityText;
        DetailsContent details2;
        String otherInformationTitle;
        String str8;
        DetailsContent details3;
        String healthAdvisoryMessage;
        String str9;
        DetailsContent details4;
        String operatingHoursTitle;
        String str10;
        DetailsContent.Facets facets;
        DetailsContent details5;
        String thrillTypeTitle;
        String str11;
        DetailsContent.Facets facets2;
        DetailsContent details6;
        String guestsMustBeTitle;
        String str12;
        DetailsContent.Facets facets3;
        DetailsContent details7;
        String agesTitle;
        String str13;
        DetailsContent.Facets facets4;
        CommonContent common2;
        String nextShowtimeLabel;
        String str14;
        CommonContent common3;
        CommonContent common4;
        String str15;
        CommonContent common5;
        String str16;
        CommonContent common6;
        String currentUserSuffix;
        CommonContent common7;
        String requiredGuestTitle;
        String str17;
        DasDetailMainDetails details8;
        String ticketRedemptionInfo;
        String norgiCollapsedAccessibility;
        String norgiExpandedAccessibility;
        DasDetailMainCommon common8;
        DasDetailMainCommon common9;
        DasDetailMainDetails details9;
        DasDetailMainFacets facets5;
        DasDetailMainDetails details10;
        DasDetailMainFacets facets6;
        DasDetailMainDetails details11;
        DasDetailMainFacets facets7;
        DasDetailMainDetails details12;
        DasDetailMainFacets facets8;
        DasDetailMainDetails details13;
        DasDetailMainDetails details14;
        DasDetailMainDetails details15;
        String partyTitleDas;
        DasDetailMainDetails details16;
        String partyTitleDas2;
        DasDetailMainDetails details17;
        DasDetailMainDetails details18;
        DasDetailMainDetails details19;
        DasDetailMainDetails details20;
        DasDetailMainDetails details21;
        DasDetailMainCommon common10;
        String offerTimeShowTimeLabel;
        DasDetailMainCommon common11;
        DasDetailMainDetails details22;
        DasDetailMainDetails details23;
        Map<String, DasDetailMainExperienceType> experienceTypes;
        DasDetailMainExperienceType dasDetailMainExperienceType;
        o oVar = this.crashHelper;
        try {
            DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dasMainDynamicData.getDocument();
            String showtimesLabel = null;
            if (dasCMSDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dasMainDynamicData.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            DasDetailMainDocument dasDetailMainDocument = (DasDetailMainDocument) this.detailMainDynamicData.getDocument();
            if ((dasDetailMainDocument != null ? dasDetailMainDocument.getDetails() : null) == null && dasCMSDocument.getDetails() == null) {
                this.crashHelper.recordHandledException(new MagicAccessDocumentFieldsNotFoundException(this.dasMainDynamicData.getDocumentId(), "details", (String) null, 4, (DefaultConstructorMarker) null));
            }
            if (dasDetailMainDocument == null || (experienceTypes = dasDetailMainDocument.getExperienceTypes()) == null || (dasDetailMainExperienceType = experienceTypes.get("das")) == null || (experienceTypeTitle = dasDetailMainExperienceType.getExperienceTypeTitle()) == null) {
                ExperienceTypesContent experienceTypes2 = dasCMSDocument.getExperienceTypes();
                experienceTypeTitle = (experienceTypes2 == null || (das = experienceTypes2.getDas()) == null) ? null : das.getExperienceTypeTitle();
            }
            if (experienceTypeTitle == null) {
                this.crashHelper.recordHandledException(new MagicAccessDocumentFieldsNotFoundException(this.dasMainDynamicData.getDocumentId(), "experienceTypes.das", (String) null, 4, (DefaultConstructorMarker) null));
            }
            if (dasDetailMainDocument == null || (details23 = dasDetailMainDocument.getDetails()) == null || (cancelButtonLabel = details23.getCancelButtonLabel()) == null) {
                DetailsContent details24 = dasCMSDocument.getDetails();
                cancelButtonLabel = details24 != null ? details24.getCancelButtonLabel() : null;
            }
            if (cancelButtonLabel == null || StringsKt.isBlank(cancelButtonLabel)) {
                this.crashHelper.recordHandledException(new MagicAccessDocumentFieldsNotFoundException(this.dasMainDynamicData.getDocumentId(), "details.cancelButtonLabel", (String) null, 4, (DefaultConstructorMarker) null));
            }
            if (dasDetailMainDocument == null || (details22 = dasDetailMainDocument.getDetails()) == null || (arriveBetween = details22.getArriveBetween()) == null) {
                DetailsContent details25 = dasCMSDocument.getDetails();
                arriveBetween = details25 != null ? details25.getArriveBetween() : null;
                if (arriveBetween != null) {
                    str = arriveBetween;
                } else {
                    arriveBetween = (dasDetailMainDocument == null || (common = dasDetailMainDocument.getCommon()) == null) ? null : common.getOfferTimeShowTimeLabel();
                    if (arriveBetween == null) {
                        str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str = arriveBetween;
                    }
                }
            } else {
                str = arriveBetween;
            }
            if (dasDetailMainDocument == null || (common11 = dasDetailMainDocument.getCommon()) == null || (offerTimeLabel = common11.getOfferTimeLabel()) == null) {
                Review review3 = dasCMSDocument.getReview();
                offerTimeLabel = review3 != null ? review3.getOfferTimeLabel() : null;
                if (offerTimeLabel == null) {
                    str2 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str2 = offerTimeLabel;
                }
            } else {
                str2 = offerTimeLabel;
            }
            String str18 = (dasDetailMainDocument == null || (common10 = dasDetailMainDocument.getCommon()) == null || (offerTimeShowTimeLabel = common10.getOfferTimeShowTimeLabel()) == null) ? str : offerTimeShowTimeLabel;
            if (dasDetailMainDocument == null || (details21 = dasDetailMainDocument.getDetails()) == null || (nonStandardDasTitle = details21.getNonStandardDasTitle()) == null) {
                DetailsContent details26 = dasCMSDocument.getDetails();
                nonStandardDasTitle = details26 != null ? details26.getNonStandardDasTitle() : null;
                if (nonStandardDasTitle == null) {
                    str3 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str3 = nonStandardDasTitle;
                }
            } else {
                str3 = nonStandardDasTitle;
            }
            if (experienceTypeTitle == null) {
                experienceTypeTitle = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(experienceTypeTitle, (String) null, 2, (DefaultConstructorMarker) null);
            if (dasDetailMainDocument == null || (details20 = dasDetailMainDocument.getDetails()) == null || (validOn = details20.getValidOn()) == null) {
                DetailsContent details27 = dasCMSDocument.getDetails();
                validOn = details27 != null ? details27.getValidOn() : null;
                if (validOn == null) {
                    str4 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str4 = validOn;
                }
            } else {
                str4 = validOn;
            }
            if (dasDetailMainDocument == null || (details19 = dasDetailMainDocument.getDetails()) == null || (validStarting = details19.getValidStarting()) == null) {
                DetailsContent details28 = dasCMSDocument.getDetails();
                validStarting = details28 != null ? details28.getValidStarting() : null;
                if (validStarting == null) {
                    str5 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str5 = validStarting;
                }
            } else {
                str5 = validStarting;
            }
            if (dasDetailMainDocument == null || (details18 = dasDetailMainDocument.getDetails()) == null || (allDay = details18.getAllDay()) == null) {
                DetailsContent details29 = dasCMSDocument.getDetails();
                allDay = details29 != null ? details29.getAllDay() : null;
                if (allDay == null) {
                    str6 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str6 = allDay;
                }
            } else {
                str6 = allDay;
            }
            if (dasDetailMainDocument == null) {
                Review review4 = dasCMSDocument.getReview();
                showTimeLabel = review4 != null ? review4.getShowTimeLabel() : null;
                if (showTimeLabel == null) {
                    str7 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                if (cancelButtonLabel == null) {
                    cancelButtonLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(cancelButtonLabel, (String) null, 2, (DefaultConstructorMarker) null);
                if (dasDetailMainDocument != null || (details17 = dasDetailMainDocument.getDetails()) == null || (locationButtonLabel = details17.getLocationButtonLabel()) == null) {
                    details = dasCMSDocument.getDetails();
                    if (details != null) {
                        locationButtonLabel = details.getLocationButtonLabel();
                    } else {
                        locationButtonLabel = null;
                    }
                    if (locationButtonLabel == null) {
                        locationButtonLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    }
                }
                TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(locationButtonLabel, (String) null, 2, (DefaultConstructorMarker) null);
                if (dasDetailMainDocument != null) {
                    TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                    details15 = dasDetailMainDocument.getDetails();
                    if (details15 != null) {
                        partyTitleDas = details15.getPartyTitleDas();
                    } else {
                        partyTitleDas = null;
                    }
                    details16 = dasDetailMainDocument.getDetails();
                    if (details16 != null) {
                        partyTitleDas2 = details16.getPartyTitleDas();
                    } else {
                        partyTitleDas2 = null;
                    }
                    accessibilityText = companion.toAccessibilityText(partyTitleDas, partyTitleDas2);
                    if (accessibilityText == null) {
                        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                        review = dasCMSDocument.getReview();
                        if (review != null) {
                            partySectionTitle = review.getPartySectionTitle();
                        } else {
                            partySectionTitle = null;
                        }
                        review2 = dasCMSDocument.getReview();
                        if (review2 != null) {
                            partySectionTitleAccessibility = review2.getPartySectionTitleAccessibility();
                        } else {
                            partySectionTitleAccessibility = null;
                        }
                        accessibilityText = companion2.toAccessibilityText(partySectionTitle, partySectionTitleAccessibility);
                    }
                } else {
                    TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
                    review = dasCMSDocument.getReview();
                    if (review != null) {
                        partySectionTitle = review.getPartySectionTitle();
                    } else {
                        partySectionTitle = null;
                    }
                    review2 = dasCMSDocument.getReview();
                    if (review2 != null) {
                        partySectionTitleAccessibility = review2.getPartySectionTitleAccessibility();
                    } else {
                        partySectionTitleAccessibility = null;
                    }
                    accessibilityText = companion3.toAccessibilityText(partySectionTitle, partySectionTitleAccessibility);
                }
                TextWithAccessibility textWithAccessibility4 = accessibilityText;
                if (dasDetailMainDocument != null || (details14 = dasDetailMainDocument.getDetails()) == null || (otherInformationTitle = details14.getOtherInformationTitle()) == null) {
                    details2 = dasCMSDocument.getDetails();
                    if (details2 != null) {
                        otherInformationTitle = details2.getOtherInformationTitle();
                    } else {
                        otherInformationTitle = null;
                    }
                    if (otherInformationTitle == null) {
                        str8 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str8 = otherInformationTitle;
                    }
                } else {
                    str8 = otherInformationTitle;
                }
                if (dasDetailMainDocument != null || (details13 = dasDetailMainDocument.getDetails()) == null || (healthAdvisoryMessage = details13.getHealthAdvisoryMessage()) == null) {
                    details3 = dasCMSDocument.getDetails();
                    if (details3 != null) {
                        healthAdvisoryMessage = details3.getHealthAdvisoryMessage();
                    } else {
                        healthAdvisoryMessage = null;
                    }
                    if (healthAdvisoryMessage == null) {
                        str9 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str9 = healthAdvisoryMessage;
                    }
                } else {
                    str9 = healthAdvisoryMessage;
                }
                if (dasDetailMainDocument != null || (details12 = dasDetailMainDocument.getDetails()) == null || (facets8 = details12.getFacets()) == null || (operatingHoursTitle = facets8.getOperatingHoursTitle()) == null) {
                    details4 = dasCMSDocument.getDetails();
                    if (details4 != null || (facets = details4.getFacets()) == null) {
                        operatingHoursTitle = null;
                    } else {
                        operatingHoursTitle = facets.getOperatingHoursTitle();
                    }
                    if (operatingHoursTitle == null) {
                        str10 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str10 = operatingHoursTitle;
                    }
                } else {
                    str10 = operatingHoursTitle;
                }
                if (dasDetailMainDocument != null || (details11 = dasDetailMainDocument.getDetails()) == null || (facets7 = details11.getFacets()) == null || (thrillTypeTitle = facets7.getThrillTypeTitle()) == null) {
                    details5 = dasCMSDocument.getDetails();
                    if (details5 != null || (facets2 = details5.getFacets()) == null) {
                        thrillTypeTitle = null;
                    } else {
                        thrillTypeTitle = facets2.getThrillTypeTitle();
                    }
                    if (thrillTypeTitle == null) {
                        str11 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str11 = thrillTypeTitle;
                    }
                } else {
                    str11 = thrillTypeTitle;
                }
                if (dasDetailMainDocument != null || (details10 = dasDetailMainDocument.getDetails()) == null || (facets6 = details10.getFacets()) == null || (guestsMustBeTitle = facets6.getGuestsMustBeTitle()) == null) {
                    details6 = dasCMSDocument.getDetails();
                    if (details6 != null || (facets3 = details6.getFacets()) == null) {
                        guestsMustBeTitle = null;
                    } else {
                        guestsMustBeTitle = facets3.getGuestsMustBeTitle();
                    }
                    if (guestsMustBeTitle == null) {
                        str12 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str12 = guestsMustBeTitle;
                    }
                } else {
                    str12 = guestsMustBeTitle;
                }
                if (dasDetailMainDocument != null || (details9 = dasDetailMainDocument.getDetails()) == null || (facets5 = details9.getFacets()) == null || (agesTitle = facets5.getAgesTitle()) == null) {
                    details7 = dasCMSDocument.getDetails();
                    if (details7 != null || (facets4 = details7.getFacets()) == null) {
                        agesTitle = null;
                    } else {
                        agesTitle = facets4.getAgesTitle();
                    }
                    if (agesTitle == null) {
                        str13 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                    } else {
                        str13 = agesTitle;
                    }
                } else {
                    str13 = agesTitle;
                }
                if (dasDetailMainDocument != null) {
                    common9 = dasDetailMainDocument.getCommon();
                    if (common9 != null) {
                        nextShowtimeLabel = common9.getNextShowtimeLabel();
                        str14 = nextShowtimeLabel;
                    } else {
                        str14 = null;
                    }
                } else {
                    common2 = dasCMSDocument.getCommon();
                    if (common2 != null) {
                        nextShowtimeLabel = common2.getNextShowtimeLabel();
                        str14 = nextShowtimeLabel;
                    } else {
                        str14 = null;
                    }
                }
                if (dasDetailMainDocument != null) {
                    common8 = dasDetailMainDocument.getCommon();
                    if (common8 != null) {
                        showtimesLabel = common8.getShowtimesLabel();
                    }
                } else {
                    common3 = dasCMSDocument.getCommon();
                    if (common3 != null) {
                        showtimesLabel = common3.getShowtimesLabel();
                    }
                }
                String str19 = showtimesLabel;
                common4 = dasCMSDocument.getCommon();
                if (common4 != null || (norgiExpandedAccessibility = common4.getNorgiExpandedAccessibility()) == null) {
                    str15 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str15 = norgiExpandedAccessibility;
                }
                common5 = dasCMSDocument.getCommon();
                if (common5 != null || (norgiCollapsedAccessibility = common5.getNorgiCollapsedAccessibility()) == null) {
                    str16 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str16 = norgiCollapsedAccessibility;
                }
                common6 = dasCMSDocument.getCommon();
                if (common6 != null || (currentUserSuffix = common6.getCurrentUserSuffix()) == null) {
                    currentUserSuffix = DasGuestQualifierContent.DEFAULT_LOGGED_IN_USER_QUALIFIER;
                }
                String str20 = currentUserSuffix;
                common7 = dasCMSDocument.getCommon();
                if (common7 != null || (requiredGuestTitle = common7.getRequiredGuestTitle()) == null) {
                    requiredGuestTitle = "(Registered)";
                }
                String str21 = requiredGuestTitle;
                if (dasDetailMainDocument != null || (details8 = dasDetailMainDocument.getDetails()) == null || (ticketRedemptionInfo = details8.getTicketRedemptionInfo()) == null) {
                    str17 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str17 = ticketRedemptionInfo;
                }
                return new Result.Success(new DasDetailScreenContent(str3, textWithAccessibility, str4, str2, str18, str, str5, str6, str7, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, str8, str9, str10, str11, str12, str13, str14, str19, str15, str16, str20, str21, str17));
            }
            DasDetailMainCommon common12 = dasDetailMainDocument.getCommon();
            if (common12 == null || (showTimeLabel = common12.getShowTimeLabel()) == null) {
                showTimeLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            str7 = showTimeLabel;
            if (cancelButtonLabel == null) {
                cancelButtonLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(cancelButtonLabel, (String) null, 2, (DefaultConstructorMarker) null);
            if (dasDetailMainDocument != null) {
                details = dasCMSDocument.getDetails();
                if (details != null) {
                    locationButtonLabel = details.getLocationButtonLabel();
                } else {
                    locationButtonLabel = null;
                }
                if (locationButtonLabel == null) {
                    locationButtonLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
            } else {
                details = dasCMSDocument.getDetails();
                if (details != null) {
                    locationButtonLabel = details.getLocationButtonLabel();
                } else {
                    locationButtonLabel = null;
                }
                if (locationButtonLabel == null) {
                    locationButtonLabel = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
            }
            TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(locationButtonLabel, (String) null, 2, (DefaultConstructorMarker) null);
            if (dasDetailMainDocument != null) {
                TextWithAccessibility.Companion companion4 = TextWithAccessibility.Companion;
                details15 = dasDetailMainDocument.getDetails();
                if (details15 != null) {
                    partyTitleDas = details15.getPartyTitleDas();
                } else {
                    partyTitleDas = null;
                }
                details16 = dasDetailMainDocument.getDetails();
                if (details16 != null) {
                    partyTitleDas2 = details16.getPartyTitleDas();
                } else {
                    partyTitleDas2 = null;
                }
                accessibilityText = companion4.toAccessibilityText(partyTitleDas, partyTitleDas2);
                if (accessibilityText == null) {
                    TextWithAccessibility.Companion companion5 = TextWithAccessibility.Companion;
                    review = dasCMSDocument.getReview();
                    if (review != null) {
                        partySectionTitle = review.getPartySectionTitle();
                    } else {
                        partySectionTitle = null;
                    }
                    review2 = dasCMSDocument.getReview();
                    if (review2 != null) {
                        partySectionTitleAccessibility = review2.getPartySectionTitleAccessibility();
                    } else {
                        partySectionTitleAccessibility = null;
                    }
                    accessibilityText = companion5.toAccessibilityText(partySectionTitle, partySectionTitleAccessibility);
                }
            } else {
                TextWithAccessibility.Companion companion6 = TextWithAccessibility.Companion;
                review = dasCMSDocument.getReview();
                if (review != null) {
                    partySectionTitle = review.getPartySectionTitle();
                } else {
                    partySectionTitle = null;
                }
                review2 = dasCMSDocument.getReview();
                if (review2 != null) {
                    partySectionTitleAccessibility = review2.getPartySectionTitleAccessibility();
                } else {
                    partySectionTitleAccessibility = null;
                }
                accessibilityText = companion6.toAccessibilityText(partySectionTitle, partySectionTitleAccessibility);
            }
            TextWithAccessibility textWithAccessibility7 = accessibilityText;
            if (dasDetailMainDocument != null) {
                details2 = dasCMSDocument.getDetails();
                if (details2 != null) {
                    otherInformationTitle = details2.getOtherInformationTitle();
                } else {
                    otherInformationTitle = null;
                }
                if (otherInformationTitle == null) {
                    str8 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str8 = otherInformationTitle;
                }
            } else {
                details2 = dasCMSDocument.getDetails();
                if (details2 != null) {
                    otherInformationTitle = details2.getOtherInformationTitle();
                } else {
                    otherInformationTitle = null;
                }
                if (otherInformationTitle == null) {
                    str8 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str8 = otherInformationTitle;
                }
            }
            if (dasDetailMainDocument != null) {
                details3 = dasCMSDocument.getDetails();
                if (details3 != null) {
                    healthAdvisoryMessage = details3.getHealthAdvisoryMessage();
                } else {
                    healthAdvisoryMessage = null;
                }
                if (healthAdvisoryMessage == null) {
                    str9 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str9 = healthAdvisoryMessage;
                }
            } else {
                details3 = dasCMSDocument.getDetails();
                if (details3 != null) {
                    healthAdvisoryMessage = details3.getHealthAdvisoryMessage();
                } else {
                    healthAdvisoryMessage = null;
                }
                if (healthAdvisoryMessage == null) {
                    str9 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str9 = healthAdvisoryMessage;
                }
            }
            if (dasDetailMainDocument != null) {
                details4 = dasCMSDocument.getDetails();
                if (details4 != null) {
                    operatingHoursTitle = null;
                } else {
                    operatingHoursTitle = null;
                }
                if (operatingHoursTitle == null) {
                    str10 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str10 = operatingHoursTitle;
                }
            } else {
                details4 = dasCMSDocument.getDetails();
                if (details4 != null) {
                    operatingHoursTitle = null;
                } else {
                    operatingHoursTitle = null;
                }
                if (operatingHoursTitle == null) {
                    str10 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str10 = operatingHoursTitle;
                }
            }
            if (dasDetailMainDocument != null) {
                details5 = dasCMSDocument.getDetails();
                if (details5 != null) {
                    thrillTypeTitle = null;
                } else {
                    thrillTypeTitle = null;
                }
                if (thrillTypeTitle == null) {
                    str11 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str11 = thrillTypeTitle;
                }
            } else {
                details5 = dasCMSDocument.getDetails();
                if (details5 != null) {
                    thrillTypeTitle = null;
                } else {
                    thrillTypeTitle = null;
                }
                if (thrillTypeTitle == null) {
                    str11 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str11 = thrillTypeTitle;
                }
            }
            if (dasDetailMainDocument != null) {
                details6 = dasCMSDocument.getDetails();
                if (details6 != null) {
                    guestsMustBeTitle = null;
                } else {
                    guestsMustBeTitle = null;
                }
                if (guestsMustBeTitle == null) {
                    str12 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str12 = guestsMustBeTitle;
                }
            } else {
                details6 = dasCMSDocument.getDetails();
                if (details6 != null) {
                    guestsMustBeTitle = null;
                } else {
                    guestsMustBeTitle = null;
                }
                if (guestsMustBeTitle == null) {
                    str12 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str12 = guestsMustBeTitle;
                }
            }
            if (dasDetailMainDocument != null) {
                details7 = dasCMSDocument.getDetails();
                if (details7 != null) {
                    agesTitle = null;
                } else {
                    agesTitle = null;
                }
                if (agesTitle == null) {
                    str13 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str13 = agesTitle;
                }
            } else {
                details7 = dasCMSDocument.getDetails();
                if (details7 != null) {
                    agesTitle = null;
                } else {
                    agesTitle = null;
                }
                if (agesTitle == null) {
                    str13 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                } else {
                    str13 = agesTitle;
                }
            }
            if (dasDetailMainDocument != null) {
                common9 = dasDetailMainDocument.getCommon();
                if (common9 != null) {
                    nextShowtimeLabel = common9.getNextShowtimeLabel();
                    str14 = nextShowtimeLabel;
                } else {
                    str14 = null;
                }
            } else {
                common2 = dasCMSDocument.getCommon();
                if (common2 != null) {
                    nextShowtimeLabel = common2.getNextShowtimeLabel();
                    str14 = nextShowtimeLabel;
                } else {
                    str14 = null;
                }
            }
            if (dasDetailMainDocument != null) {
                common8 = dasDetailMainDocument.getCommon();
                if (common8 != null) {
                    showtimesLabel = common8.getShowtimesLabel();
                }
            } else {
                common3 = dasCMSDocument.getCommon();
                if (common3 != null) {
                    showtimesLabel = common3.getShowtimesLabel();
                }
            }
            String str110 = showtimesLabel;
            common4 = dasCMSDocument.getCommon();
            if (common4 != null) {
                str15 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            } else {
                str15 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            common5 = dasCMSDocument.getCommon();
            if (common5 != null) {
                str16 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            } else {
                str16 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            common6 = dasCMSDocument.getCommon();
            if (common6 != null) {
                currentUserSuffix = DasGuestQualifierContent.DEFAULT_LOGGED_IN_USER_QUALIFIER;
            } else {
                currentUserSuffix = DasGuestQualifierContent.DEFAULT_LOGGED_IN_USER_QUALIFIER;
            }
            String str22 = currentUserSuffix;
            common7 = dasCMSDocument.getCommon();
            if (common7 != null) {
                requiredGuestTitle = "(Registered)";
            } else {
                requiredGuestTitle = "(Registered)";
            }
            String str23 = requiredGuestTitle;
            if (dasDetailMainDocument != null) {
                str17 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            } else {
                str17 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            return new Result.Success(new DasDetailScreenContent(str3, textWithAccessibility, str4, str2, str18, str, str5, str6, str7, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, str8, str9, str10, str11, str12, str13, str14, str110, str15, str16, str22, str23, str17));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}

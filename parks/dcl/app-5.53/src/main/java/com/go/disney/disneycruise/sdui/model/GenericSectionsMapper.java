package com.go.disney.disneycruise.sdui.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template1000;
import com.go.disney.disneycruise.common.model.sdui.templates.Template1001;
import com.go.disney.disneycruise.common.model.sdui.templates.Template17;
import com.go.disney.disneycruise.common.model.sdui.templates.Template205;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template30;
import com.go.disney.disneycruise.common.model.sdui.templates.Template300;
import com.go.disney.disneycruise.common.model.sdui.templates.Template301;
import com.go.disney.disneycruise.common.model.sdui.templates.Template302;
import com.go.disney.disneycruise.common.model.sdui.templates.Template303;
import com.go.disney.disneycruise.common.model.sdui.templates.Template304;
import com.go.disney.disneycruise.common.model.sdui.templates.Template313;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template400;
import com.go.disney.disneycruise.common.model.sdui.templates.Template401;
import com.go.disney.disneycruise.common.model.sdui.templates.Template402;
import com.go.disney.disneycruise.common.model.sdui.templates.Template403;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template417;
import com.go.disney.disneycruise.common.model.sdui.templates.Template418;
import com.go.disney.disneycruise.common.model.sdui.templates.Template419;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.common.model.sdui.templates.Template421;
import com.go.disney.disneycruise.common.model.sdui.templates.Template422;
import com.go.disney.disneycruise.common.model.sdui.templates.Template423;
import com.go.disney.disneycruise.common.model.sdui.templates.Template424;
import com.go.disney.disneycruise.common.model.sdui.templates.Template425;
import com.go.disney.disneycruise.common.model.sdui.templates.Template426;
import com.go.disney.disneycruise.common.model.sdui.templates.Template427;
import com.go.disney.disneycruise.common.model.sdui.templates.Template428;
import com.go.disney.disneycruise.common.model.sdui.templates.Template429;
import com.go.disney.disneycruise.common.model.sdui.templates.Template43;
import com.go.disney.disneycruise.common.model.sdui.templates.Template430;
import com.go.disney.disneycruise.common.model.sdui.templates.Template431;
import com.go.disney.disneycruise.common.model.sdui.templates.Template432;
import com.go.disney.disneycruise.common.model.sdui.templates.Template434;
import com.go.disney.disneycruise.common.model.sdui.templates.Template435;
import com.go.disney.disneycruise.common.model.sdui.templates.Template437;
import com.go.disney.disneycruise.common.model.sdui.templates.Template438;
import com.go.disney.disneycruise.common.model.sdui.templates.Template439;
import com.go.disney.disneycruise.common.model.sdui.templates.Template44;
import com.go.disney.disneycruise.common.model.sdui.templates.Template440;
import com.go.disney.disneycruise.common.model.sdui.templates.Template441;
import com.go.disney.disneycruise.common.model.sdui.templates.Template45;
import com.go.disney.disneycruise.common.model.sdui.templates.Template451;
import com.go.disney.disneycruise.common.model.sdui.templates.Template452;
import com.go.disney.disneycruise.common.model.sdui.templates.Template455;
import com.go.disney.disneycruise.common.model.sdui.templates.Template456;
import com.go.disney.disneycruise.common.model.sdui.templates.Template457;
import com.go.disney.disneycruise.common.model.sdui.templates.Template46;
import com.go.disney.disneycruise.common.model.sdui.templates.Template6;
import com.go.disney.disneycruise.common.model.sdui.templates.Template8;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseLandingMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper;
import com.go.disney.disneycruise.util.RuntimeTypeAdapterFactory;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.vo.TextSection;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GenericSectionsMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/sdui/model/GenericSectionsMapper;", "", "<init>", "()V", "", "json", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "getPageFromJson", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "getTemplateFromJson", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "templates", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;", "separator", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "mapTemplatesListIntoRmsList", "(Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;)Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nGenericSectionsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericSectionsMapper.kt\ncom/go/disney/disneycruise/sdui/model/GenericSectionsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1863#2:291\n1864#2:293\n1#3:292\n*S KotlinDebug\n*F\n+ 1 GenericSectionsMapper.kt\ncom/go/disney/disneycruise/sdui/model/GenericSectionsMapper\n*L\n214#1:291\n214#1:293\n*E\n"})
public final class GenericSectionsMapper {
    public static final GenericSectionsMapper INSTANCE = new GenericSectionsMapper();

    @JvmStatic
    @JvmOverloads
    public static final List<RecyclerViewType> mapTemplatesListIntoRmsList(List<? extends Template> list) {
        return mapTemplatesListIntoRmsList$default(list, null, 2, null);
    }

    private GenericSectionsMapper() {
    }

    @JvmStatic
    public static final Template38 getPageFromJson(String json) throws JsonParseException {
        Intrinsics.checkNotNullParameter(json, "json");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapterFactory(RuntimeTypeAdapterFactory.of(Template.class, "code", true).registerSubtype(Template6.class, FutureCruiseLandingMapper.SECTION_CODE_VIRTUAL_QUEUE).registerSubtype(Template8.class, HowDoesItWorkMapper.SECTION_CODE_HEADER).registerSubtype(Template17.class, FutureCruiseLandingMapper.SECTION_CODE_DESCRIPTION).registerSubtype(Template30.class, "00000030").registerSubtype(Template205.class, "00000205").registerSubtype(Template210.class, "00000210").registerSubtype(Template300.class, "00000300").registerSubtype(Template303.class, "00000303").registerSubtype(Template301.class, "00000301").registerSubtype(Template302.class, "00000302").registerSubtype(Template313.class, "00000313").registerSubtype(Template400.class, "00000400").registerSubtype(Template401.class, "00000401").registerSubtype(Template402.class, "00000402").registerSubtype(Template403.class, "00000403").registerSubtype(Template417.class, "00000417").registerSubtype(Template418.class, "00000418").registerSubtype(Template419.class, "00000419").registerSubtype(Template421.class, "00000421").registerSubtype(Template422.class, "00000422").registerSubtype(Template423.class, "00000423").registerSubtype(Template424.class, "00000424").registerSubtype(Template425.class, "00000425").registerSubtype(Template426.class, "00000426").registerSubtype(Template431.class, "00000431").registerSubtype(Template429.class, "00000429").registerSubtype(Template430.class, "00000430").registerSubtype(Template432.class, "00000432").registerSubtype(Template428.class, "00000428").registerSubtype(Template427.class, "00000427").registerSubtype(Template434.class, "00000434").registerSubtype(Template435.class, "00000435").registerSubtype(Template437.class, "00000437").registerSubtype(Template438.class, "00000438").registerSubtype(Template439.class, "00000439").registerSubtype(Template440.class, "00000440").registerSubtype(Template441.class, "00000441").registerSubtype(Template451.class, "00000451").registerSubtype(Template452.class, "00000452").registerSubtype(Template455.class, "00000455").registerSubtype(Template456.class, "00000456").registerSubtype(Template457.class, "00000457").registerSubtype(Template1000.class, "1000").registerSubtype(Template1001.class, "1001")).create();
        return (Template38) (gsonCreate == null ? gsonCreate.fromJson(json, Template38.class) : GsonInstrumentation.fromJson(gsonCreate, json, Template38.class));
    }

    @JvmStatic
    public static final Template getTemplateFromJson(String json) throws JsonParseException {
        Gson gsonCreate = new GsonBuilder().registerTypeAdapterFactory(RuntimeTypeAdapterFactory.of(Template.class, "code", true).registerSubtype(Template6.class, FutureCruiseLandingMapper.SECTION_CODE_VIRTUAL_QUEUE).registerSubtype(Template8.class, HowDoesItWorkMapper.SECTION_CODE_HEADER).registerSubtype(Template17.class, FutureCruiseLandingMapper.SECTION_CODE_DESCRIPTION).registerSubtype(Template30.class, "00000030").registerSubtype(Template42.class, "00000042").registerSubtype(Template43.class, "00000043").registerSubtype(Template44.class, "00000044").registerSubtype(Template45.class, "00000045").registerSubtype(Template46.class, "00000046").registerSubtype(Template205.class, "00000205").registerSubtype(Template210.class, "00000210").registerSubtype(Template300.class, "00000300").registerSubtype(Template301.class, "00000301").registerSubtype(Template302.class, "00000302").registerSubtype(Template303.class, "00000303").registerSubtype(Template304.class, "00000304").registerSubtype(Template313.class, "00000313").registerSubtype(Template400.class, "00000400").registerSubtype(Template401.class, "00000401").registerSubtype(Template402.class, "00000402").registerSubtype(Template403.class, "00000403").registerSubtype(Template415.class, "00000415").registerSubtype(Template417.class, "00000417").registerSubtype(Template418.class, "00000418").registerSubtype(Template419.class, "00000419").registerSubtype(Template421.class, "00000421").registerSubtype(Template422.class, "00000422").registerSubtype(Template423.class, "00000423").registerSubtype(Template424.class, "00000424").registerSubtype(Template425.class, "00000425").registerSubtype(Template426.class, "00000426").registerSubtype(Template431.class, "00000431").registerSubtype(Template427.class, "00000427").registerSubtype(Template428.class, "00000428").registerSubtype(Template429.class, "00000429").registerSubtype(Template430.class, "00000430").registerSubtype(Template432.class, "00000432").registerSubtype(Template434.class, "00000434").registerSubtype(Template435.class, "00000435").registerSubtype(Template437.class, "00000437").registerSubtype(Template438.class, "00000438").registerSubtype(Template439.class, "00000439").registerSubtype(Template440.class, "00000440").registerSubtype(Template441.class, "00000441").registerSubtype(Template451.class, "00000451").registerSubtype(Template452.class, "00000452").registerSubtype(Template455.class, "00000455").registerSubtype(Template456.class, "00000456").registerSubtype(Template457.class, "00000457").registerSubtype(Template1000.class, "1000").registerSubtype(Template1001.class, "1001")).create();
        return (Template) (gsonCreate == null ? gsonCreate.fromJson(json, Template.class) : GsonInstrumentation.fromJson(gsonCreate, json, Template.class));
    }

    public static /* synthetic */ List mapTemplatesListIntoRmsList$default(List list, Template313 template313, int i, Object obj) {
        if ((i & 2) != 0) {
            template313 = null;
        }
        return mapTemplatesListIntoRmsList(list, template313);
    }

    @JvmStatic
    @JvmOverloads
    public static final List<RecyclerViewType> mapTemplatesListIntoRmsList(List<? extends Template> templates, Template313 separator) {
        ArrayList arrayList = new ArrayList();
        if (templates != null) {
            try {
                for (Template template : templates) {
                    if (template instanceof Template6) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template6) template));
                    } else if (template instanceof Template17) {
                        List<TextSection> listSplitIntoTextSections = StringUtils.splitIntoTextSections(((Template17) template).getDescription());
                        Intrinsics.checkNotNullExpressionValue(listSplitIntoTextSections, "splitIntoTextSections(...)");
                        arrayList.addAll(listSplitIntoTextSections);
                    } else if (template instanceof Template30) {
                        RecyclerViewType rm = GenericSectionsMapperUtilsKt.toRM((Template30) template);
                        if (rm != null) {
                            arrayList.add(rm);
                        }
                    } else if (template instanceof Template205) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template205) template));
                    } else if (template instanceof Template210) {
                        RecyclerViewType rm2 = GenericSectionsMapperUtilsKt.toRM((Template210) template);
                        if (rm2 != null) {
                            arrayList.add(rm2);
                        }
                    } else if (template instanceof Template300) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template300) template));
                    } else if (template instanceof Template301) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template301) template));
                    } else if (template instanceof Template302) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template302) template));
                        if (separator != null) {
                            arrayList.add(GenericSectionsMapperUtilsKt.toRM(separator));
                        }
                    } else if (template instanceof Template304) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template304) template));
                        if (separator != null) {
                            arrayList.add(GenericSectionsMapperUtilsKt.toRM(separator));
                        }
                    } else if (template instanceof Template303) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template303) template));
                    } else if (template instanceof Template313) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template313) template));
                    } else if (template instanceof Template400) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template400) template));
                    } else if (template instanceof Template401) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template401) template));
                    } else if (template instanceof Template402) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template402) template));
                    } else if (template instanceof Template403) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template403) template));
                    } else if (template instanceof Template417) {
                        arrayList.add(new BlankSpaceDelegate.Dimension(null, ((Template417) template).getSize(), 1, null));
                    } else if (template instanceof Template418) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template418) template));
                    } else if (template instanceof Template419) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template419) template));
                    } else if (template instanceof Template421) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template421) template));
                    } else if (template instanceof Template422) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template422) template));
                    } else if (template instanceof Template423) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template423) template));
                    } else if (template instanceof Template424) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template424) template));
                    } else if (template instanceof Template425) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template425) template));
                    } else if (template instanceof Template426) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template426) template));
                    } else if (template instanceof Template431) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template431) template));
                    } else if (template instanceof Template427) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template427) template));
                    } else if (template instanceof Template428) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template428) template));
                    } else if (template instanceof Template429) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template429) template));
                    } else if (template instanceof Template430) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template430) template));
                    } else if (template instanceof Template432) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template432) template));
                    } else if (template instanceof Template434) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template434) template));
                    } else if (template instanceof Template435) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template435) template));
                    } else if (template instanceof Template437) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template437) template));
                    } else if (template instanceof Template438) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template438) template));
                    } else if (template instanceof Template440) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template440) template));
                    } else if (template instanceof Template441) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template441) template));
                    } else if (template instanceof Template451) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template451) template));
                    } else if (template instanceof Template452) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template452) template));
                    } else if (template instanceof Template455) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template455) template));
                    } else if (template instanceof Template456) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template456) template));
                    } else if (template instanceof Template457) {
                        arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template457) template));
                    } else {
                        String str = "";
                        if (template instanceof Template1000) {
                            String code = template.getCode();
                            if (code == null) {
                                code = "";
                            }
                            String description = ((Template1000) template).getDescription();
                            List<HomeScreenContent.Bookables.Section.Tile> tiles = ((Template1000) template).getTiles();
                            if (tiles == null) {
                                tiles = CollectionsKt.emptyList();
                            }
                            String title = ((Template1000) template).getTitle();
                            if (title != null) {
                                str = title;
                            }
                            arrayList.add(new HomeScreenContent.Bookables.Section(code, description, tiles, str));
                        } else if (template instanceof Template1001) {
                            String action = ((Template1001) template).getAction();
                            String str2 = action == null ? "" : action;
                            String code2 = template.getCode();
                            String str3 = code2 == null ? "" : code2;
                            String label = ((Template1001) template).getLabel();
                            String str4 = label == null ? "" : label;
                            String icon = ((Template1001) template).getIcon();
                            arrayList.add(new HomeScreenContent.Bookables.Section.Tile(str2, str3, str4, icon == null ? "" : icon, ((Template1001) template).getMedia()));
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }
}

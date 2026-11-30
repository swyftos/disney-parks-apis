package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressErrors;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCountryDropDownMenuKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDropdownViewKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBannerKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.UKPostalCodeVisualTransformation;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.AddressUIState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.FormType;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.AddressViewModel;
import i1.jb;
import i1.jg;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0081\u0002\u0010\u0019\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\f2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u008f\u0002\u0010*\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0#2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00162\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u0010H\u0003¢\u0006\u0004\b*\u0010+\u001a\u008f\u0002\u0010/\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0#2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00162\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u0010H\u0003¢\u0006\u0004\b/\u0010+\u001aÙ\u0001\u00101\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00162\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u0010H\u0003¢\u0006\u0004\b1\u00102\u001a\u0081\u0002\u00105\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00162\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u00104\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u0010H\u0003¢\u0006\u0004\b5\u00106\u001a\u001f\u00109\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\tH\u0003¢\u0006\u0004\b9\u0010:\u001aA\u0010>\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010\u000e2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0006\u0010=\u001a\u00020\u000eH\u0003¢\u0006\u0004\b>\u0010?\u001ai\u0010C\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\t2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00162\u0006\u0010A\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\bC\u0010D\u001aS\u0010I\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\b\b\u0002\u0010F\u001a\u00020E2\b\b\u0002\u0010H\u001a\u00020G2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u0010H\u0003¢\u0006\u0004\bI\u0010J\u001aI\u0010M\u001a\u00020\u00032\b\b\u0002\u0010L\u001a\u00020K2\u0006\u0010;\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\fj\u0002`\u00102\u0006\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000eH\u0003¢\u0006\u0004\bM\u0010N\u001a)\u0010P\u001a\u00020\u00032\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u000e2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\bP\u0010Q\u001a%\u0010R\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\bR\u0010S\u001a1\u0010T\u001a\u00020\u00032\b\b\u0002\u0010L\u001a\u00020K2\u0006\u00107\u001a\u00020\u000e2\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\bT\u0010U\u001a\u000f\u0010V\u001a\u00020\u0003H\u0007¢\u0006\u0004\bV\u0010W*\"\u0010X\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\f2\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\f*\"\u0010Y\"\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\f2\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\f¨\u0006Z²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/AddressViewModel;", "addressViewModel", "Lkotlin/Function0;", "", "onBack", "AddressRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/AddressViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/AddressUIState;", "uiState", "", "countryPickerExpanded", "onCountryPickerDismiss", "Lkotlin/Function1;", "onCountryExpandChange", "", "onCountryChange", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/OnStringChanged;", "onUpdateAddress1", "onUpdateAddress2", "onUpdateZipCode", "onUpdateCity", "onUpdateState", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/OnBooleanChanged;", "onShowAddress2", "onSave", "AddressScreenContent", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/AddressUIState;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;", "addressStaticContent", "addressLine1Value", "addressLine2Value", "showAddressLine2", "zipCodeValue", "cityValue", "provinceStateValue", "", "statesList", "addressLineErrorText", "addressLine2ErrorText", "stateOrProvinceError", "cityErrorText", "zipCodeErrorText", "USForm", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "providencesList", "onUpdatePostalCode", "onUpdateProvidence", "CanadaForm", "onUpdatePostCode", "UKForm", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "territoryValue", "onUpdateTerritory", "GeneralForm", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "text", "showErrorBanner", "ErrorBannerMessage", "(Ljava/lang/String;ZLn1/m;I)V", "value", "errorText", "label", "Address1TextField", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ln1/m;I)V", "showAddress2", "textFieldLabel", "textActionLabel", "Address2TextField", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "Lo3/e1;", "visualTransformation", "Lp0/n2;", "keyboardOptions", "ZipCodeTextField", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo3/e1;Lp0/n2;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "CityTextField", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ln1/m;II)V", "onClick", "SaveButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "AddressTopBar", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "TextAction", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "AddressScreenPreview", "(Ln1/m;I)V", "OnStringChanged", "OnBooleanChanged", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInAddressScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAddressScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInAddressScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,691:1\n75#2:692\n68#3:693\n57#3,10:694\n1282#4,6:704\n1282#4,6:710\n1282#4,6:716\n1282#4,6:722\n1282#4,6:728\n1282#4,6:734\n1282#4,6:740\n1282#4,6:746\n1282#4,6:752\n1282#4,6:758\n1282#4,6:764\n1282#4,6:771\n1282#4,6:777\n1282#4,6:820\n1282#4,6:830\n1282#4,6:836\n1282#4,6:879\n1282#4,6:889\n1282#4,6:895\n1282#4,6:901\n1282#4,6:907\n1282#4,6:913\n1282#4,6:919\n1282#4,6:925\n1282#4,6:931\n1282#4,6:937\n1282#4,6:943\n1282#4,6:951\n113#5:770\n113#5:783\n113#5:842\n113#5:949\n113#5:950\n113#5:961\n113#5:962\n113#5:963\n113#5:1048\n99#6:784\n97#6,8:785\n106#6:829\n99#6:843\n97#6,8:844\n106#6:888\n99#6:1010\n95#6,10:1011\n106#6:1052\n80#7,6:793\n87#7,3:808\n90#7,2:817\n94#7:828\n80#7,6:852\n87#7,3:867\n90#7,2:876\n94#7:887\n80#7,6:973\n87#7,3:988\n90#7,2:997\n94#7:1002\n80#7,6:1021\n87#7,3:1036\n90#7,2:1045\n94#7:1051\n391#8,9:799\n400#8:819\n401#8,2:826\n391#8,9:858\n400#8:878\n401#8,2:885\n391#8,9:979\n400#8,3:999\n391#8,9:1027\n400#8:1047\n401#8,2:1049\n4360#9,6:811\n4360#9,6:870\n4360#9,6:991\n4360#9,6:1039\n85#10:957\n85#10:958\n117#10,2:959\n87#11:964\n85#11,8:965\n94#11:1003\n434#12:1004\n507#12,5:1005\n*S KotlinDebug\n*F\n+ 1 CheckInAddressScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInAddressScreenKt\n*L\n61#1:692\n61#1:693\n61#1:694,10\n65#1:704,6\n70#1:710,6\n71#1:716,6\n72#1:722,6\n76#1:728,6\n77#1:734,6\n78#1:740,6\n79#1:746,6\n80#1:752,6\n81#1:758,6\n82#1:764,6\n256#1:771,6\n273#1:777,6\n298#1:820,6\n330#1:830,6\n345#1:836,6\n367#1:879,6\n395#1:889,6\n411#1:895,6\n449#1:901,6\n464#1:907,6\n479#1:913,6\n508#1:919,6\n532#1:925,6\n543#1:931,6\n562#1:937,6\n586#1:943,6\n621#1:951,6\n112#1:770\n286#1:783\n355#1:842\n608#1:949\n609#1:950\n119#1:961\n120#1:962\n121#1:963\n630#1:1048\n283#1:784\n283#1:785,8\n283#1:829\n352#1:843\n352#1:844,8\n352#1:888\n625#1:1010\n625#1:1011,10\n625#1:1052\n283#1:793,6\n283#1:808,3\n283#1:817,2\n283#1:828\n352#1:852,6\n352#1:867,3\n352#1:876,2\n352#1:887\n114#1:973,6\n114#1:988,3\n114#1:997,2\n114#1:1002\n625#1:1021,6\n625#1:1036,3\n625#1:1045,2\n625#1:1051\n283#1:799,9\n283#1:819\n283#1:826,2\n352#1:858,9\n352#1:878\n352#1:885,2\n114#1:979,9\n114#1:999,3\n625#1:1027,9\n625#1:1047\n625#1:1049,2\n283#1:811,6\n352#1:870,6\n114#1:991,6\n625#1:1039,6\n64#1:957\n65#1:958\n65#1:959,2\n114#1:964\n114#1:965,8\n114#1:1003\n274#1:1004\n274#1:1005,5\n*E\n"})
public final class CheckInAddressScreenKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FormType.values().length];
            try {
                iArr[FormType.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FormType.CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FormType.GB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FormType.ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void Address1TextField(final String str, final String str2, final Function1<? super String, Unit> function1, final String str3, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-1532515270);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str3) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1532515270, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.Address1TextField (CheckInAddressScreen.kt:504)");
            }
            boolean z = (i2 & 896) == 256;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.Address1TextField$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            CheckInTextFieldKt.CheckInTextField(str, (Function1) objN, null, str3, !(str2 == null || str2.length() == 0), null, v1.v.e(1165734023, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.Address1TextField$lambda$1(str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), false, null, null, false, null, null, mVar2, (i2 & 14) | 1572864 | (i2 & 7168), 0, 8100);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.Address1TextField$lambda$2(str, str2, function1, str3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address1TextField$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address1TextField$lambda$1(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1165734023, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.Address1TextField.<anonymous> (CheckInAddressScreen.kt:511)");
            }
            if (str == null || str.length() == 0) {
                mVar.s(-743459493);
            } else {
                mVar.s(-723228831);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address1TextField$lambda$2(String str, String str2, Function1 function1, String str3, int i, n1.m mVar, int i2) {
        Address1TextField(str, str2, function1, str3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void Address2TextField(final String str, final boolean z, final Function1<? super String, Unit> function1, final Function1<? super Boolean, Unit> function2, final String str2, final String str3, final String str4, n1.m mVar, final int i) {
        int i2;
        String str5;
        n1.m mVarA = mVar.A(-1512683297);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            str5 = str2;
            i2 |= mVarA.changed(str5) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            str5 = str2;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.changed(str3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= mVarA.changed(str4) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i2) != 599186, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1512683297, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.Address2TextField (CheckInAddressScreen.kt:527)");
            }
            if (z) {
                mVarA.s(-1550969777);
                boolean z2 = (i2 & 896) == 256;
                Object objN = mVarA.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h0
                        public final Object invoke(Object obj) {
                            return CheckInAddressScreenKt.Address2TextField$lambda$0$0(function1, (String) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                CheckInTextFieldKt.CheckInTextField(str, (Function1) objN, null, str5, !(str4 == null || str4.length() == 0), null, v1.v.e(706313549, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInAddressScreenKt.Address2TextField$lambda$1(str4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), false, null, null, false, null, null, mVarA, (i2 & 14) | 1572864 | ((i2 >> 3) & 7168), 0, 8100);
                mVarA = mVarA;
                mVarA.q();
            } else {
                mVarA.s(-1550602985);
                boolean z3 = (i2 & 7168) == 2048;
                Object objN2 = mVarA.N();
                if (z3 || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o0
                        public final Object invoke() {
                            return CheckInAddressScreenKt.Address2TextField$lambda$2$0(function2);
                        }
                    };
                    mVarA.G(objN2);
                }
                TextAction(null, str3, (Function0) objN2, mVarA, (i2 >> 12) & 112, 1);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.Address2TextField$lambda$3(str, z, function1, function2, str2, str3, str4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address2TextField$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address2TextField$lambda$1(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(706313549, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.Address2TextField.<anonymous> (CheckInAddressScreen.kt:535)");
            }
            if (str == null || str.length() == 0) {
                mVar.s(721354901);
            } else {
                mVar.s(742206803);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address2TextField$lambda$2$0(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Address2TextField$lambda$3(String str, boolean z, Function1 function1, Function1 function2, String str2, String str3, String str4, int i, n1.m mVar, int i2) {
        Address2TextField(str, z, function1, function2, str2, str3, str4, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddressRoute(@Nullable AddressViewModel addressViewModel, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        final AddressViewModel addressViewModel2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-661970351);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                addressViewModel2 = addressViewModel;
                if (mVarA.P(addressViewModel2)) {
                    i4 = 4;
                }
                i3 = i | i4;
            } else {
                addressViewModel2 = addressViewModel;
            }
            i4 = 2;
            i3 = i | i4;
        } else {
            addressViewModel2 = addressViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i5 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                addressViewModel2 = (AddressViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(AddressViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                i5 &= -15;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-661970351, i5, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.AddressRoute (CheckInAddressScreen.kt:62)");
            }
            n1.v4 v4VarA = n1.j4.a(addressViewModel2.getUiState(), (CoroutineContext) null, mVarA, 0, 1);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            AddressUIState addressUIStateAddressRoute$lambda$0 = AddressRoute$lambda$0(v4VarA);
            boolean zAddressRoute$lambda$2 = AddressRoute$lambda$2(b2Var);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v
                    public final Object invoke() {
                        return CheckInAddressScreenKt.AddressRoute$lambda$4$0(b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.AddressRoute$lambda$5$0(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            boolean zP = mVarA.P(addressViewModel2);
            Object objN4 = mVarA.N();
            if (zP || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.AddressRoute$lambda$6$0(addressViewModel2, b2Var, (String) obj);
                    }
                };
                mVarA.G(objN4);
            }
            Function1 function3 = (Function1) objN4;
            boolean zP2 = mVarA.P(addressViewModel2);
            Object objN5 = mVarA.N();
            if (zP2 || objN5 == aVar.a()) {
                objN5 = new CheckInAddressScreenKt$AddressRoute$4$1(addressViewModel2);
                mVarA.G(objN5);
            }
            Function1 function4 = (KFunction) objN5;
            boolean zP3 = mVarA.P(addressViewModel2);
            Object objN6 = mVarA.N();
            if (zP3 || objN6 == aVar.a()) {
                objN6 = new CheckInAddressScreenKt$AddressRoute$5$1(addressViewModel2);
                mVarA.G(objN6);
            }
            Function1 function5 = (KFunction) objN6;
            boolean zP4 = mVarA.P(addressViewModel2);
            Object objN7 = mVarA.N();
            if (zP4 || objN7 == aVar.a()) {
                objN7 = new CheckInAddressScreenKt$AddressRoute$6$1(addressViewModel2);
                mVarA.G(objN7);
            }
            Function1 function6 = (KFunction) objN7;
            boolean zP5 = mVarA.P(addressViewModel2);
            Object objN8 = mVarA.N();
            if (zP5 || objN8 == aVar.a()) {
                objN8 = new CheckInAddressScreenKt$AddressRoute$7$1(addressViewModel2);
                mVarA.G(objN8);
            }
            Function1 function7 = (KFunction) objN8;
            boolean zP6 = mVarA.P(addressViewModel2);
            Object objN9 = mVarA.N();
            if (zP6 || objN9 == aVar.a()) {
                objN9 = new CheckInAddressScreenKt$AddressRoute$8$1(addressViewModel2);
                mVarA.G(objN9);
            }
            Function1 function8 = (KFunction) objN9;
            boolean zP7 = mVarA.P(addressViewModel2);
            Object objN10 = mVarA.N();
            if (zP7 || objN10 == aVar.a()) {
                objN10 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.AddressRoute$lambda$12$0(addressViewModel2, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN10);
            }
            Function1 function9 = (Function1) objN10;
            boolean zP8 = mVarA.P(addressViewModel2) | ((i5 & 112) == 32);
            Object objN11 = mVarA.N();
            if (zP8 || objN11 == aVar.a()) {
                objN11 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a0
                    public final Object invoke() {
                        return CheckInAddressScreenKt.AddressRoute$lambda$13$0(addressViewModel2, function0);
                    }
                };
                mVarA.G(objN11);
            }
            AddressViewModel addressViewModel3 = addressViewModel2;
            AddressScreenContent(addressUIStateAddressRoute$lambda$0, zAddressRoute$lambda$2, function1, function2, function3, function4, function5, function6, function7, function8, function9, (Function0) objN11, function0, mVarA, 3456, (i5 << 3) & 896);
            if (n1.w.P()) {
                n1.w.X();
            }
            addressViewModel2 = addressViewModel3;
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.AddressRoute$lambda$14(addressViewModel2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final AddressUIState AddressRoute$lambda$0(n1.v4<AddressUIState> v4Var) {
        return (AddressUIState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressRoute$lambda$12$0(AddressViewModel addressViewModel, boolean z) {
        addressViewModel.showAddress2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressRoute$lambda$13$0(AddressViewModel addressViewModel, Function0 function0) {
        addressViewModel.onSaveAddress(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressRoute$lambda$14(AddressViewModel addressViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        AddressRoute(addressViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final boolean AddressRoute$lambda$2(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void AddressRoute$lambda$3(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressRoute$lambda$4$0(n1.b2 b2Var) {
        AddressRoute$lambda$3(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressRoute$lambda$5$0(n1.b2 b2Var, boolean z) {
        AddressRoute$lambda$3(b2Var, !AddressRoute$lambda$2(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressRoute$lambda$6$0(AddressViewModel addressViewModel, n1.b2 b2Var, String str) {
        Intrinsics.checkNotNullParameter(str, "countryCode");
        addressViewModel.onCountryChange(str);
        AddressRoute$lambda$3(b2Var, false);
        return Unit.INSTANCE;
    }

    public static final void AddressScreenContent(@NotNull final AddressUIState addressUIState, final boolean z, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @NotNull final Function1<? super String, Unit> function3, @NotNull final Function1<? super String, Unit> function4, @NotNull final Function1<? super String, Unit> function5, @NotNull final Function1<? super String, Unit> function6, @NotNull final Function1<? super String, Unit> function7, @NotNull final Function1<? super Boolean, Unit> function8, @NotNull final Function0<Unit> function9, @NotNull final Function0<Unit> function10, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        int i4;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(addressUIState, "uiState");
        Intrinsics.checkNotNullParameter(function0, "onCountryPickerDismiss");
        Intrinsics.checkNotNullParameter(function1, "onCountryExpandChange");
        Intrinsics.checkNotNullParameter(function2, "onCountryChange");
        Intrinsics.checkNotNullParameter(function3, "onUpdateAddress1");
        Intrinsics.checkNotNullParameter(function4, "onUpdateAddress2");
        Intrinsics.checkNotNullParameter(function5, "onUpdateZipCode");
        Intrinsics.checkNotNullParameter(function6, "onUpdateCity");
        Intrinsics.checkNotNullParameter(function7, "onUpdateState");
        Intrinsics.checkNotNullParameter(function8, "onShowAddress2");
        Intrinsics.checkNotNullParameter(function9, "onSave");
        Intrinsics.checkNotNullParameter(function10, "onBack");
        n1.m mVarA = mVar.A(1812784642);
        if ((i & 6) == 0) {
            i3 = i | (mVarA.P(addressUIState) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA.P(function5) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= mVarA.P(function6) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= mVarA.P(function7) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.P(function8) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function9) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.P(function10) ? 256 : 128;
        }
        int i6 = i4;
        if (mVarA.e(((i5 & 306783379) == 306783378 && (i6 & 147) == 146) ? false : true, i5 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1812784642, i5, i6, "com.disney.wdpro.eservices_ui.olci.ui.screens.AddressScreenContent (CheckInAddressScreen.kt:102)");
            }
            mVar2 = mVarA;
            jb.f((androidx.compose.ui.e) null, v1.v.e(-2117008698, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.AddressScreenContent$lambda$0(addressUIState, function10, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, (Function2) null, (Function2) null, 0, androidx.compose.ui.graphics.i0.b.k(), 0L, androidx.compose.foundation.layout.x3.d(x3.h.h(0), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), v1.v.e(-1996937327, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInAddressScreenKt.AddressScreenContent$lambda$1(addressUIState, z, function1, function0, function2, function3, function4, function8, function5, function6, function7, function9, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, 806879280, 189);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.AddressScreenContent$lambda$2(addressUIState, z, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreenContent$lambda$0(AddressUIState addressUIState, Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2117008698, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.AddressScreenContent.<anonymous> (CheckInAddressScreen.kt:105)");
            }
            AddressDetailView addressScreenStaticContent = addressUIState.getAddressScreenStaticContent();
            String title = addressScreenStaticContent != null ? addressScreenStaticContent.getTitle() : null;
            if (title == null) {
                title = "";
            }
            AddressTopBar(title, function0, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreenContent$lambda$1(AddressUIState addressUIState, boolean z, Function1 function1, Function0 function0, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function9, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        AddressErrors errors;
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar2.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar2.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1996937327, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.AddressScreenContent.<anonymous> (CheckInAddressScreen.kt:113)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.l2.i(androidx.compose.foundation.layout.p2.l(androidx.compose.foundation.layout.i3.f(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), s2Var), androidx.compose.foundation.l2.d(0, mVar2, 0, 1), false, (d0.w0) null, false, 14, (Object) null), x3.h.h(16), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(24), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            float fH = x3.h.h(20);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.t(fH, aVar2.l()), aVar2.k(), mVar2, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarR);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = n1.z4.a(mVar2);
            n1.z4.b(mVarA, d0VarA, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            AddressDetailView addressScreenStaticContent = addressUIState.getAddressScreenStaticContent();
            String requiredFields = (addressScreenStaticContent == null || (errors = addressScreenStaticContent.getErrors()) == null) ? null : errors.getRequiredFields();
            if (requiredFields == null) {
                requiredFields = "";
            }
            ErrorBannerMessage(requiredFields, addressUIState.isDataIncomplete(), mVar2, 0);
            String countryCode = addressUIState.getCountryCode();
            AddressDetailView addressScreenStaticContent2 = addressUIState.getAddressScreenStaticContent();
            String countryPlaceholder = addressScreenStaticContent2 != null ? addressScreenStaticContent2.getCountryPlaceholder() : null;
            if (countryPlaceholder == null) {
                countryPlaceholder = "";
            }
            CheckInCountryDropDownMenuKt.CountryDropdownMenu(null, countryCode, countryPlaceholder, addressUIState.getCountryList(), z, function1, function0, function2, addressUIState.getCountryCodeError(), mVar2, 0, 1);
            int i3 = WhenMappings.$EnumSwitchMapping$0[addressUIState.getFormType().ordinal()];
            if (i3 == 1) {
                mVar2.s(1254470410);
                USForm(addressUIState.getAddressScreenStaticContent(), addressUIState.getAddress1(), addressUIState.getAddress2(), addressUIState.getShowAddressLine2(), addressUIState.getZipCode(), addressUIState.getCityTerritory(), addressUIState.getStateOrProvince(), addressUIState.getStateProvinceList(), function3, addressUIState.getAddressLineErrorText(), addressUIState.getAddressLine2ErrorText(), addressUIState.getStateOrProvinceError(), addressUIState.getCityErrorText(), addressUIState.getZipCodeError(), function4, function5, function6, function7, function8, mVar, 0, 0);
                mVar2 = mVar;
                mVar2.q();
            } else if (i3 == 2) {
                mVar2.s(1255675225);
                CanadaForm(addressUIState.getAddressScreenStaticContent(), addressUIState.getAddress1(), addressUIState.getAddress2(), addressUIState.getShowAddressLine2(), addressUIState.getZipCode(), addressUIState.getCityTerritory(), addressUIState.getStateOrProvince(), addressUIState.getStateProvinceList(), function3, addressUIState.getAddressLineErrorText(), addressUIState.getAddressLine2ErrorText(), addressUIState.getStateOrProvinceError(), addressUIState.getCityErrorText(), addressUIState.getZipCodeError(), function4, function5, function6, function7, function8, mVar, 0, 0);
                mVar2 = mVar;
                mVar2.q();
            } else if (i3 == 3) {
                mVar2.s(1256888131);
                UKForm(addressUIState.getAddressScreenStaticContent(), addressUIState.getAddress1(), addressUIState.getAddress2(), addressUIState.getShowAddressLine2(), addressUIState.getZipCode(), addressUIState.getCityTerritory(), function3, addressUIState.getAddressLineErrorText(), addressUIState.getAddressLine2ErrorText(), addressUIState.getCityErrorText(), addressUIState.getZipCodeError(), function4, function5, function6, function7, mVar, 0, 0);
                mVar2 = mVar;
                mVar2.q();
            } else if (i3 != 4) {
                mVar2.s(1258963860);
                mVar2.q();
            } else {
                mVar2.s(1257852510);
                GeneralForm(addressUIState.getAddressScreenStaticContent(), addressUIState.getAddress1(), addressUIState.getAddress2(), addressUIState.getShowAddressLine2(), addressUIState.getZipCode(), addressUIState.getCityTerritory(), addressUIState.getStateOrProvince(), function3, addressUIState.getAddressLineErrorText(), addressUIState.getAddressLine2ErrorText(), addressUIState.getStateOrProvinceError(), addressUIState.getCityErrorText(), addressUIState.getZipCodeError(), function4, function5, function6, function8, function7, mVar, 0, 0);
                mVar2 = mVar;
                mVar2.q();
            }
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), mVar2, 0);
            AddressDetailView addressScreenStaticContent3 = addressUIState.getAddressScreenStaticContent();
            String primaryButtonText = addressScreenStaticContent3 != null ? addressScreenStaticContent3.getPrimaryButtonText() : null;
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            SaveButton(primaryButtonText, function9, mVar2, 0, 0);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreenContent$lambda$2(AddressUIState addressUIState, boolean z, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function9, Function0 function10, int i, int i2, n1.m mVar, int i3) {
        AddressScreenContent(addressUIState, z, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, mVar, n1.b3.a(i | 1), n1.b3.a(i2));
        return Unit.INSTANCE;
    }

    public static final void AddressScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-601211294);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-601211294, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.AddressScreenPreview (CheckInAddressScreen.kt:647)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInAddressScreenKt.INSTANCE.getLambda$1174899307$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.AddressScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        AddressScreenPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void AddressTopBar(final String str, final Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(38479953);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(38479953, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.AddressTopBar (CheckInAddressScreen.kt:613)");
            }
            CheckInTopBarKt.CheckInDetailTopBar(str, function0, mVarA, i2 & WebSocketProtocol.PAYLOAD_SHORT);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.AddressTopBar$lambda$0(str, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddressTopBar$lambda$0(String str, Function0 function0, int i, n1.m mVar, int i2) {
        AddressTopBar(str, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CanadaForm(final AddressDetailView addressDetailView, final String str, final String str2, final boolean z, final String str3, final String str4, final String str5, final List<String> list, final Function1<? super String, Unit> function1, final String str6, final String str7, final String str8, final String str9, final String str10, final Function1<? super String, Unit> function2, final Function1<? super Boolean, Unit> function3, final Function1<? super String, Unit> function4, final Function1<? super String, Unit> function5, final Function1<? super String, Unit> function6, n1.m mVar, final int i, final int i2) {
        int i3;
        String str11;
        boolean z2;
        String str12;
        int i4;
        n1.m mVarA = mVar.A(-1837612266);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(addressDetailView) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str11 = str;
            i3 |= mVarA.changed(str11) ? 32 : 16;
        } else {
            str11 = str;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            str12 = str3;
            i3 |= mVarA.changed(str12) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            str12 = str3;
        }
        if ((i & 196608) == 0) {
            i3 |= mVarA.changed(str4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.changed(str5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= mVarA.P(list) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= mVarA.P(function1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= mVarA.changed(str6) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.changed(str7) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(str8) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.changed(str9) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.changed(str10) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= mVarA.P(function5) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= mVarA.P(function6) ? 67108864 : 33554432;
        }
        int i5 = i4;
        if (mVarA.e(((i3 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1837612266, i3, i5, "com.disney.wdpro.eservices_ui.olci.ui.screens.CanadaForm (CheckInAddressScreen.kt:326)");
            }
            String addressLine1Placeholder = addressDetailView != null ? addressDetailView.getAddressLine1Placeholder() : null;
            if (addressLine1Placeholder == null) {
                addressLine1Placeholder = "";
            }
            boolean z3 = (i3 & 234881024) == 67108864;
            Object objN = mVarA.N();
            if (z3 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.CanadaForm$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            Address1TextField(str11, str6, (Function1) objN, addressLine1Placeholder, mVarA, ((i3 >> 3) & 14) | ((i3 >> 24) & 112));
            String addressLine2Placeholder = addressDetailView != null ? addressDetailView.getAddressLine2Placeholder() : null;
            String str13 = addressLine2Placeholder == null ? "" : addressLine2Placeholder;
            String showAddressLine2ButtonText = addressDetailView != null ? addressDetailView.getShowAddressLine2ButtonText() : null;
            int i6 = i5 >> 6;
            Address2TextField(str2, z2, function2, function3, str13, showAddressLine2ButtonText == null ? "" : showAddressLine2ButtonText, str7, mVarA, ((i3 >> 6) & WebSocketProtocol.PAYLOAD_SHORT) | (i6 & 896) | (i6 & 7168) | ((i5 << 18) & 3670016));
            String postalCodePlaceholder = addressDetailView != null ? addressDetailView.getPostalCodePlaceholder() : null;
            String str14 = postalCodePlaceholder == null ? "" : postalCodePlaceholder;
            boolean z4 = (3670016 & i5) == 1048576;
            Object objN2 = mVarA.N();
            if (z4 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.CanadaForm$lambda$1$0(function4, (String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            int i7 = i3 >> 12;
            ZipCodeTextField(str12, str14, str10, null, null, (Function1) objN2, mVarA, (i7 & 14) | ((i5 >> 3) & 896), 24);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.r(x3.h.h(20)), b2.e.a.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarB, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            String cityPlaceholder = addressDetailView != null ? addressDetailView.getCityPlaceholder() : null;
            CityTextField(androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.2f, false, 2, (Object) null), str4, function5, cityPlaceholder == null ? "" : cityPlaceholder, str9, mVarA, (i7 & 112) | ((i5 >> 15) & 896) | ((i5 << 6) & 57344), 0);
            String provincePlaceholder = addressDetailView != null ? addressDetailView.getProvincePlaceholder() : null;
            String str15 = provincePlaceholder == null ? "" : provincePlaceholder;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.layout.f3.d(g3Var, aVar, 0.75f, false, 2, (Object) null);
            boolean z5 = (234881024 & i5) == 67108864;
            Object objN3 = mVarA.N();
            if (z5 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.CanadaForm$lambda$2$0$0(function6, (String) obj);
                    }
                };
                mVarA.G(objN3);
            }
            CheckInDropdownViewKt.DropdownPicker(eVarD, str5, (Function1) objN3, str15, list, str8, mVarA, ((i3 >> 15) & 112) | ((i3 >> 9) & 57344) | ((i5 << 12) & 458752), 0);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.CanadaForm$lambda$3(addressDetailView, str, str2, z, str3, str4, str5, list, function1, str6, str7, str8, str9, str10, function2, function3, function4, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CanadaForm$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CanadaForm$lambda$1$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "input");
        function1.invoke(StringsKt.take(str, 10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CanadaForm$lambda$2$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CanadaForm$lambda$3(AddressDetailView addressDetailView, String str, String str2, boolean z, String str3, String str4, String str5, List list, Function1 function1, String str6, String str7, String str8, String str9, String str10, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, int i2, n1.m mVar, int i3) {
        CanadaForm(addressDetailView, str, str2, z, str3, str4, str5, list, function1, str6, str7, str8, str9, str10, function2, function3, function4, function5, function6, mVar, n1.b3.a(i | 1), n1.b3.a(i2));
        return Unit.INSTANCE;
    }

    private static final void CityTextField(androidx.compose.ui.e eVar, final String str, final Function1<? super String, Unit> function1, final String str2, final String str3, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        String str4;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(-1165157361);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str4 = str;
            i3 |= mVarA.changed(str4) ? 32 : 16;
        } else {
            str4 = str;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.changed(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1165157361, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CityTextField (CheckInAddressScreen.kt:584)");
            }
            boolean z = str3.length() > 0;
            boolean z2 = (i3 & 896) == 256;
            Object objN = mVarA.N();
            if (z2 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.CityTextField$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i5 = ((i3 >> 3) & 14) | 1572864 | ((i3 << 6) & 896) | (i3 & 7168);
            mVar2 = mVarA;
            CheckInTextFieldKt.CheckInTextField(str4, (Function1) objN, eVar4, str2, z, null, v1.v.e(-721371166, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.CityTextField$lambda$1(str3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), false, null, null, false, null, null, mVar2, i5, 0, 8096);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.CityTextField$lambda$2(eVar3, str, function1, str2, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CityTextField$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CityTextField$lambda$1(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-721371166, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CityTextField.<anonymous> (CheckInAddressScreen.kt:588)");
            }
            if (str.length() > 0) {
                mVar.s(1647983304);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            } else {
                mVar.s(1625695296);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CityTextField$lambda$2(androidx.compose.ui.e eVar, String str, Function1 function1, String str2, String str3, int i, int i2, n1.m mVar, int i3) {
        CityTextField(eVar, str, function1, str2, str3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void ErrorBannerMessage(String str, final boolean z, n1.m mVar, final int i) {
        int i2;
        final String str2;
        n1.m mVarA = mVar.A(791851172);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(791851172, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ErrorBannerMessage (CheckInAddressScreen.kt:490)");
            }
            if (z) {
                mVarA.s(2077966903);
                str2 = str;
                CheckInErrorBannerKt.CheckInErrorBanner(str2, null, null, null, null, mVarA, i2 & 14, 30);
            } else {
                str2 = str;
                mVarA.s(2058191166);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str2 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.ErrorBannerMessage$lambda$0(str2, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerMessage$lambda$0(String str, boolean z, int i, n1.m mVar, int i2) {
        ErrorBannerMessage(str, z, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void GeneralForm(final AddressDetailView addressDetailView, final String str, final String str2, final boolean z, final String str3, final String str4, final String str5, final Function1<? super String, Unit> function1, final String str6, final String str7, final String str8, final String str9, final String str10, final Function1<? super String, Unit> function2, final Function1<? super Boolean, Unit> function3, final Function1<? super String, Unit> function4, final Function1<? super String, Unit> function5, final Function1<? super String, Unit> function6, n1.m mVar, final int i, final int i2) {
        int i3;
        String str11;
        boolean z2;
        String str12;
        int i4;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-247917344);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(addressDetailView) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str11 = str;
            i3 |= mVarA.changed(str11) ? 32 : 16;
        } else {
            str11 = str;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            str12 = str3;
            i3 |= mVarA.changed(str12) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            str12 = str3;
        }
        if ((i & 196608) == 0) {
            i3 |= mVarA.changed(str4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.changed(str5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= mVarA.P(function1) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= mVarA.changed(str6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= mVarA.changed(str7) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.changed(str8) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(str9) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.changed(str10) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= mVarA.P(function4) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= mVarA.P(function5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= mVarA.P(function6) ? 8388608 : 4194304;
        }
        int i5 = i4;
        if (mVarA.e(((i3 & 306783379) == 306783378 && (4793491 & i5) == 4793490) ? false : true, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-247917344, i3, i5, "com.disney.wdpro.eservices_ui.olci.ui.screens.GeneralForm (CheckInAddressScreen.kt:445)");
            }
            String addressLine1Placeholder = addressDetailView != null ? addressDetailView.getAddressLine1Placeholder() : null;
            if (addressLine1Placeholder == null) {
                addressLine1Placeholder = "";
            }
            boolean z3 = (i3 & 29360128) == 8388608;
            Object objN = mVarA.N();
            if (z3 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.GeneralForm$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            Address1TextField(str11, str6, (Function1) objN, addressLine1Placeholder, mVarA, ((i3 >> 3) & 14) | ((i3 >> 21) & 112));
            String addressLine2Placeholder = addressDetailView != null ? addressDetailView.getAddressLine2Placeholder() : null;
            if (addressLine2Placeholder == null) {
                addressLine2Placeholder = "";
            }
            String showAddressLine2ButtonText = addressDetailView != null ? addressDetailView.getShowAddressLine2ButtonText() : null;
            int i6 = i5 >> 3;
            Address2TextField(str2, z2, function2, function3, addressLine2Placeholder, showAddressLine2ButtonText == null ? "" : showAddressLine2ButtonText, str7, mVarA, ((i3 >> 6) & WebSocketProtocol.PAYLOAD_SHORT) | (i6 & 896) | (i6 & 7168) | ((i3 >> 9) & 3670016));
            String postalCodePlaceholder = addressDetailView != null ? addressDetailView.getPostalCodePlaceholder() : null;
            String str13 = postalCodePlaceholder == null ? "" : postalCodePlaceholder;
            boolean z4 = (458752 & i5) == 131072;
            Object objN2 = mVarA.N();
            if (z4 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.GeneralForm$lambda$1$0(function4, (String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            int i7 = i3 >> 12;
            ZipCodeTextField(str12, str13, str10, null, null, (Function1) objN2, mVarA, (i7 & 14) | (i5 & 896), 24);
            String cityPlaceholder = addressDetailView != null ? addressDetailView.getCityPlaceholder() : null;
            CityTextField(null, str4, function6, cityPlaceholder == null ? "" : cityPlaceholder, str9, mVarA, (i7 & 112) | ((i5 >> 15) & 896) | ((i5 << 9) & 57344), 1);
            boolean z5 = (i5 & 3670016) == 1048576;
            Object objN3 = mVarA.N();
            if (z5 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.GeneralForm$lambda$2$0(function5, (String) obj);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function7 = (Function1) objN3;
            String territoryPlaceholder = addressDetailView != null ? addressDetailView.getTerritoryPlaceholder() : null;
            CheckInTextFieldKt.CheckInTextField(str5, function7, null, territoryPlaceholder == null ? "" : territoryPlaceholder, fb.m.b(str8), null, v1.v.e(99968499, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.GeneralForm$lambda$3(str8, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), false, null, null, false, null, null, mVarA, ((i3 >> 18) & 14) | 1572864, 0, 8100);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.GeneralForm$lambda$4(addressDetailView, str, str2, z, str3, str4, str5, function1, str6, str7, str8, str9, str10, function2, function3, function4, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneralForm$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneralForm$lambda$1$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "input");
        function1.invoke(StringsKt.take(str, 10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneralForm$lambda$2$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneralForm$lambda$3(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(99968499, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.GeneralForm.<anonymous> (CheckInAddressScreen.kt:482)");
            }
            if (fb.m.b(str)) {
                mVar.s(1580448982);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            } else {
                mVar.s(1729698991);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneralForm$lambda$4(AddressDetailView addressDetailView, String str, String str2, boolean z, String str3, String str4, String str5, Function1 function1, String str6, String str7, String str8, String str9, String str10, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, int i2, n1.m mVar, int i3) {
        GeneralForm(addressDetailView, str, str2, z, str3, str4, str5, function1, str6, str7, str8, str9, str10, function2, function3, function4, function5, function6, mVar, n1.b3.a(i | 1), n1.b3.a(i2));
        return Unit.INSTANCE;
    }

    private static final void SaveButton(final String str, Function0<Unit> function0, n1.m mVar, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        n1.m mVarA = mVar.A(229248856);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                str = null;
            }
            if (n1.w.P()) {
                n1.w.Y(229248856, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.SaveButton (CheckInAddressScreen.kt:601)");
            }
            int i5 = ((i3 >> 3) & 14) | 384;
            function1 = function0;
            CheckInButtonKt.CheckInButton(function1, str == null ? "" : str, androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(88)), ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(16), 1, (Object) null), null, mVarA, i5, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function1 = function0;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.SaveButton$lambda$0(str, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SaveButton$lambda$0(String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        SaveButton(str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    private static final void TextAction(androidx.compose.ui.e eVar, final String str, Function0<Unit> function0, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function0<Unit> function1;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function2;
        n1.w3 w3VarC;
        int i4;
        androidx.compose.ui.e eVar4;
        Function0<Unit> function3;
        Object objN;
        n1.m mVarA = mVar.A(-1240419093);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= mVarA.P(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i4 = i6;
                } else {
                    i4 = i6;
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function3 = (Function0) objN;
                } else {
                    function3 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1240419093, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TextAction (CheckInAddressScreen.kt:620)");
                }
                int i7 = ((i3 >> 6) & 14) | 817889280 | ((i3 << 3) & 112);
                Function0<Unit> function4 = function3;
                i1.y0.m(function4, eVar4, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, androidx.compose.foundation.layout.p2.g(ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 3, (Object) null), (f0.m) null, v1.v.e(53914894, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInAddressScreenKt.TextAction$lambda$1(str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, i7, 380);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function2 = function4;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                function2 = function1;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInAddressScreenKt.TextAction$lambda$2(eVar3, str, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                i4 = i6;
            } else {
                i4 = i6;
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                function3 = (Function0) objN;
            } else {
                function3 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-1240419093, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TextAction (CheckInAddressScreen.kt:620)");
            }
            int i8 = ((i3 >> 6) & 14) | 817889280 | ((i3 << 3) & 112);
            Function0<Unit> function5 = function3;
            i1.y0.m(function5, eVar4, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, androidx.compose.foundation.layout.p2.g(ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 3, (Object) null), (f0.m) null, v1.v.e(53914894, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInAddressScreenKt.TextAction$lambda$1(str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, i8, 380);
            if (n1.w.P()) {
                n1.w.X();
            }
            function2 = function5;
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            function2 = function1;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.TextAction$lambda$2(eVar3, str, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextAction$lambda$1(String str, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(53914894, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TextAction.<anonymous> (CheckInAddressScreen.kt:624)");
            }
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarB, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(12), ResortKeyFragment.ALPHA_INVISIBLE, 11, (Object) null);
            n3.e0.a aVar3 = n3.e0.b;
            jg.j("+", eVarR, e3.a.a(R.color.vista_primary, mVar, 0), (p0.i3) null, x3.w.i(32), (n3.z) null, aVar3.c(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 1597494, 0, 262056);
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_primary, mVar, 0), (p0.i3) null, x3.w.i(20), (n3.z) null, aVar3.c(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 1597440, 0, 262058);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextAction$lambda$2(androidx.compose.ui.e eVar, String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        TextAction(eVar, str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void UKForm(final AddressDetailView addressDetailView, final String str, final String str2, final boolean z, final String str3, final String str4, final Function1<? super String, Unit> function1, final String str5, final String str6, final String str7, final String str8, final Function1<? super String, Unit> function2, final Function1<? super Boolean, Unit> function3, final Function1<? super String, Unit> function4, final Function1<? super String, Unit> function5, n1.m mVar, final int i, final int i2) {
        int i3;
        String str9;
        boolean z2;
        int i4;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-1148975145);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(addressDetailView) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str9 = str;
            i3 |= mVarA.changed(str9) ? 32 : 16;
        } else {
            str9 = str;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.changed(str3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= mVarA.changed(str4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.P(function1) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= mVarA.changed(str5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= mVarA.changed(str6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= mVarA.changed(str7) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.changed(str8) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.P(function3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(function4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function5) ? 16384 : 8192;
        }
        int i5 = i4;
        if (mVarA.e(((i3 & 306783379) == 306783378 && (i5 & 9363) == 9362) ? false : true, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1148975145, i3, i5, "com.disney.wdpro.eservices_ui.olci.ui.screens.UKForm (CheckInAddressScreen.kt:391)");
            }
            String addressLine1Placeholder = addressDetailView != null ? addressDetailView.getAddressLine1Placeholder() : null;
            if (addressLine1Placeholder == null) {
                addressLine1Placeholder = "";
            }
            String str10 = addressLine1Placeholder;
            boolean z3 = (i3 & 3670016) == 1048576;
            Object objN = mVarA.N();
            if (z3 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.UKForm$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            Address1TextField(str9, str5, (Function1) objN, str10, mVarA, ((i3 >> 3) & 14) | ((i3 >> 18) & 112));
            String addressLine2Placeholder = addressDetailView != null ? addressDetailView.getAddressLine2Placeholder() : null;
            String str11 = addressLine2Placeholder == null ? "" : addressLine2Placeholder;
            String showAddressLine2ButtonText = addressDetailView != null ? addressDetailView.getShowAddressLine2ButtonText() : null;
            if (showAddressLine2ButtonText == null) {
                showAddressLine2ButtonText = "";
            }
            int i6 = i3 >> 6;
            int i7 = i5 << 3;
            Address2TextField(str2, z2, function2, function3, str11, showAddressLine2ButtonText, str6, mVarA, (i6 & WebSocketProtocol.PAYLOAD_SHORT) | (i7 & 896) | (i7 & 7168) | (i6 & 3670016));
            UKPostalCodeVisualTransformation uKPostalCodeVisualTransformation = UKPostalCodeVisualTransformation.INSTANCE;
            String postcodePlaceholder = addressDetailView != null ? addressDetailView.getPostcodePlaceholder() : null;
            String str12 = postcodePlaceholder == null ? "" : postcodePlaceholder;
            boolean z4 = (i5 & 7168) == 2048;
            Object objN2 = mVarA.N();
            if (z4 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.UKForm$lambda$1$0(function4, (String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function6 = (Function1) objN2;
            int i8 = i3 >> 12;
            ZipCodeTextField(str3, str12, str8, uKPostalCodeVisualTransformation, null, function6, mVarA, (i8 & 14) | 3072 | ((i5 << 6) & 896), 16);
            mVar2 = mVarA;
            String townPlaceholder = addressDetailView != null ? addressDetailView.getTownPlaceholder() : null;
            CityTextField(null, str4, function5, townPlaceholder == null ? "" : townPlaceholder, str7, mVar2, ((i5 >> 6) & 896) | (i8 & 112) | ((i3 >> 15) & 57344), 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.UKForm$lambda$2(addressDetailView, str, str2, z, str3, str4, function1, str5, str6, str7, str8, function2, function3, function4, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UKForm$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UKForm$lambda$1$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "input");
        function1.invoke(StringsKt.take(str, 10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UKForm$lambda$2(AddressDetailView addressDetailView, String str, String str2, boolean z, String str3, String str4, Function1 function1, String str5, String str6, String str7, String str8, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i, int i2, n1.m mVar, int i3) {
        UKForm(addressDetailView, str, str2, z, str3, str4, function1, str5, str6, str7, str8, function2, function3, function4, function5, mVar, n1.b3.a(i | 1), n1.b3.a(i2));
        return Unit.INSTANCE;
    }

    private static final void USForm(final AddressDetailView addressDetailView, final String str, final String str2, final boolean z, final String str3, final String str4, final String str5, final List<String> list, final Function1<? super String, Unit> function1, final String str6, final String str7, final String str8, final String str9, final String str10, final Function1<? super String, Unit> function2, final Function1<? super Boolean, Unit> function3, final Function1<? super String, Unit> function4, final Function1<? super String, Unit> function5, final Function1<? super String, Unit> function6, n1.m mVar, final int i, final int i2) {
        int i3;
        String str11;
        boolean z2;
        String str12;
        int i4;
        n1.m mVarA = mVar.A(2001287782);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(addressDetailView) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str11 = str;
            i3 |= mVarA.changed(str11) ? 32 : 16;
        } else {
            str11 = str;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            str12 = str3;
            i3 |= mVarA.changed(str12) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            str12 = str3;
        }
        if ((i & 196608) == 0) {
            i3 |= mVarA.changed(str4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.changed(str5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= mVarA.P(list) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= mVarA.P(function1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= mVarA.changed(str6) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.changed(str7) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(str8) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.changed(str9) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.changed(str10) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= mVarA.P(function5) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= mVarA.P(function6) ? 67108864 : 33554432;
        }
        int i5 = i4;
        if (mVarA.e(((i3 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2001287782, i3, i5, "com.disney.wdpro.eservices_ui.olci.ui.screens.USForm (CheckInAddressScreen.kt:252)");
            }
            String addressLine1Placeholder = addressDetailView != null ? addressDetailView.getAddressLine1Placeholder() : null;
            if (addressLine1Placeholder == null) {
                addressLine1Placeholder = "";
            }
            boolean z3 = (i3 & 234881024) == 67108864;
            Object objN = mVarA.N();
            if (z3 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.USForm$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            Address1TextField(str11, str6, (Function1) objN, addressLine1Placeholder, mVarA, ((i3 >> 3) & 14) | ((i3 >> 24) & 112));
            String addressLine2Placeholder = addressDetailView != null ? addressDetailView.getAddressLine2Placeholder() : null;
            String str13 = addressLine2Placeholder == null ? "" : addressLine2Placeholder;
            String showAddressLine2ButtonText = addressDetailView != null ? addressDetailView.getShowAddressLine2ButtonText() : null;
            int i6 = i5 >> 6;
            Address2TextField(str2, z2, function2, function3, str13, showAddressLine2ButtonText == null ? "" : showAddressLine2ButtonText, str7, mVarA, ((i3 >> 6) & WebSocketProtocol.PAYLOAD_SHORT) | (i6 & 896) | (i6 & 7168) | ((i5 << 18) & 3670016));
            p0.n2 n2Var = new p0.n2(0, (Boolean) null, o3.a0.b.d(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 123, (DefaultConstructorMarker) null);
            String zipCodePlaceholder = addressDetailView != null ? addressDetailView.getZipCodePlaceholder() : null;
            String str14 = zipCodePlaceholder == null ? "" : zipCodePlaceholder;
            boolean z4 = (3670016 & i5) == 1048576;
            Object objN2 = mVarA.N();
            if (z4 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.USForm$lambda$1$0(function4, (String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            int i7 = i3 >> 12;
            ZipCodeTextField(str12, str14, str10, null, n2Var, (Function1) objN2, mVarA, (i7 & 14) | 24576 | ((i5 >> 3) & 896), 8);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.r(x3.h.h(20)), b2.e.a.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarB, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            String cityPlaceholder = addressDetailView != null ? addressDetailView.getCityPlaceholder() : null;
            CityTextField(androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.2f, false, 2, (Object) null), str4, function5, cityPlaceholder == null ? "" : cityPlaceholder, str9, mVarA, (i7 & 112) | ((i5 >> 15) & 896) | ((i5 << 6) & 57344), 0);
            String statePlaceholder = addressDetailView != null ? addressDetailView.getStatePlaceholder() : null;
            String str15 = statePlaceholder == null ? "" : statePlaceholder;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.layout.f3.d(g3Var, aVar, 0.75f, false, 2, (Object) null);
            boolean z5 = (234881024 & i5) == 67108864;
            Object objN3 = mVarA.N();
            if (z5 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.USForm$lambda$2$0$0(function6, (String) obj);
                    }
                };
                mVarA.G(objN3);
            }
            CheckInDropdownViewKt.DropdownPicker(eVarD, str5, (Function1) objN3, str15, list, str8, mVarA, ((i3 >> 15) & 112) | ((i3 >> 9) & 57344) | ((i5 << 12) & 458752), 0);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.USForm$lambda$3(addressDetailView, str, str2, z, str3, str4, str5, list, function1, str6, str7, str8, str9, str10, function2, function3, function4, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit USForm$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit USForm$lambda$1$0(Function1 function1, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "input");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        function1.invoke(StringsKt.take(sb.toString(), 10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit USForm$lambda$2$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit USForm$lambda$3(AddressDetailView addressDetailView, String str, String str2, boolean z, String str3, String str4, String str5, List list, Function1 function1, String str6, String str7, String str8, String str9, String str10, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i, int i2, n1.m mVar, int i3) {
        USForm(addressDetailView, str, str2, z, str3, str4, str5, list, function1, str6, str7, str8, str9, str10, function2, function3, function4, function5, function6, mVar, n1.b3.a(i | 1), n1.b3.a(i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0165  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0179  */
    private static final void ZipCodeTextField(final String str, final String str2, final String str3, o3.e1 e1Var, p0.n2 n2Var, final Function1<? super String, Unit> function1, n1.m mVar, final int i, final int i2) {
        int i3;
        o3.e1 e1Var2;
        p0.n2 n2Var2;
        boolean z;
        n1.m mVar2;
        final o3.e1 e1Var3;
        final p0.n2 n2Var3;
        n1.w3 w3VarC;
        o3.e1 e1VarC;
        o3.e1 e1Var4;
        p0.n2 n2Var4;
        boolean z2;
        boolean z3;
        Object objN;
        int i4;
        n1.m mVarA = mVar.A(-759382063);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str3) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                e1Var2 = e1Var;
                i3 |= mVarA.changed(e1Var2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    n2Var2 = n2Var;
                    int i6 = mVarA.changed(n2Var2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                    i3 |= i6;
                } else {
                    n2Var2 = n2Var;
                }
                i3 |= i6;
            } else {
                n2Var2 = n2Var;
            }
            if ((196608 & i) == 0) {
                if (mVarA.P(function1)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i5 != 0) {
                        e1VarC = o3.e1.a.c();
                    } else {
                        e1VarC = e1Var2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        e1Var4 = e1VarC;
                        n2Var4 = new p0.n2(o3.z.b.a(), (Boolean) null, o3.a0.b.h(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 122, (DefaultConstructorMarker) null);
                    } else {
                        e1Var4 = e1VarC;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-759382063, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ZipCodeTextField (CheckInAddressScreen.kt:558)");
                    }
                    if (str3.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = (i3 & 458752) == 131072;
                    objN = mVarA.N();
                    if (z3 || objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g0
                            public final Object invoke(Object obj) {
                                return CheckInAddressScreenKt.ZipCodeTextField$lambda$0$0(function1, (String) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    int i7 = i3 << 6;
                    mVar2 = mVarA;
                    CheckInTextFieldKt.CheckInTextField(str, (Function1) objN, null, str2, z2, e1Var4, v1.v.e(576283038, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInAddressScreenKt.ZipCodeTextField$lambda$1(str3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), false, null, n2Var4, false, null, null, mVar2, (458752 & i7) | (i3 & 14) | 1572864 | (i7 & 7168) | ((i3 << 15) & 1879048192), 0, 7556);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    e1Var3 = e1Var4;
                    n2Var3 = n2Var4;
                } else {
                    mVarA.n();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    e1Var4 = e1Var2;
                }
                n2Var4 = n2Var2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-759382063, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ZipCodeTextField (CheckInAddressScreen.kt:558)");
                }
                if (str3.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 458752) == 131072) {
                }
                objN = mVarA.N();
                if (z3) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g0
                        public final Object invoke(Object obj) {
                            return CheckInAddressScreenKt.ZipCodeTextField$lambda$0$0(function1, (String) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g0
                        public final Object invoke(Object obj) {
                            return CheckInAddressScreenKt.ZipCodeTextField$lambda$0$0(function1, (String) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                int i8 = i3 << 6;
                mVar2 = mVarA;
                CheckInTextFieldKt.CheckInTextField(str, (Function1) objN, null, str2, z2, e1Var4, v1.v.e(576283038, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInAddressScreenKt.ZipCodeTextField$lambda$1(str3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), false, null, n2Var4, false, null, null, mVar2, (458752 & i8) | (i3 & 14) | 1572864 | (i8 & 7168) | ((i3 << 15) & 1879048192), 0, 7556);
                if (n1.w.P()) {
                    n1.w.X();
                }
                e1Var3 = e1Var4;
                n2Var3 = n2Var4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                e1Var3 = e1Var2;
                n2Var3 = n2Var2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInAddressScreenKt.ZipCodeTextField$lambda$2(str, str2, str3, e1Var3, n2Var3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        e1Var2 = e1Var;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                n2Var2 = n2Var;
                if (mVarA.changed(n2Var2)) {
                }
                i3 |= i6;
            } else {
                n2Var2 = n2Var;
            }
            i3 |= i6;
        } else {
            n2Var2 = n2Var;
        }
        if ((196608 & i) == 0) {
            if (mVarA.P(function1)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    e1VarC = o3.e1.a.c();
                } else {
                    e1VarC = e1Var2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    e1Var4 = e1VarC;
                    n2Var4 = new p0.n2(o3.z.b.a(), (Boolean) null, o3.a0.b.h(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 122, (DefaultConstructorMarker) null);
                } else {
                    e1Var4 = e1VarC;
                    n2Var4 = n2Var2;
                }
            } else {
                if (i5 != 0) {
                    e1VarC = o3.e1.a.c();
                } else {
                    e1VarC = e1Var2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    e1Var4 = e1VarC;
                    n2Var4 = new p0.n2(o3.z.b.a(), (Boolean) null, o3.a0.b.h(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 122, (DefaultConstructorMarker) null);
                } else {
                    e1Var4 = e1VarC;
                    n2Var4 = n2Var2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-759382063, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ZipCodeTextField (CheckInAddressScreen.kt:558)");
            }
            if (str3.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 458752) == 131072) {
            }
            objN = mVarA.N();
            if (z3) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.ZipCodeTextField$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g0
                    public final Object invoke(Object obj) {
                        return CheckInAddressScreenKt.ZipCodeTextField$lambda$0$0(function1, (String) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i9 = i3 << 6;
            mVar2 = mVarA;
            CheckInTextFieldKt.CheckInTextField(str, (Function1) objN, null, str2, z2, e1Var4, v1.v.e(576283038, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.ZipCodeTextField$lambda$1(str3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), false, null, n2Var4, false, null, null, mVar2, (458752 & i9) | (i3 & 14) | 1572864 | (i9 & 7168) | ((i3 << 15) & 1879048192), 0, 7556);
            if (n1.w.P()) {
                n1.w.X();
            }
            e1Var3 = e1Var4;
            n2Var3 = n2Var4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            e1Var3 = e1Var2;
            n2Var3 = n2Var2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAddressScreenKt.ZipCodeTextField$lambda$2(str, str2, str3, e1Var3, n2Var3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZipCodeTextField$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZipCodeTextField$lambda$1(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(576283038, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ZipCodeTextField.<anonymous> (CheckInAddressScreen.kt:569)");
            }
            if (str.length() > 0) {
                mVar.s(1063747836);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            } else {
                mVar.s(1041959300);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZipCodeTextField$lambda$2(String str, String str2, String str3, o3.e1 e1Var, p0.n2 n2Var, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        ZipCodeTextField(str, str2, str3, e1Var, n2Var, function1, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}

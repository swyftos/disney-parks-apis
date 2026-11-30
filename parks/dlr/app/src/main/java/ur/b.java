package ur;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yr.HawkeyeRawPinTabBarContent;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lur/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/x;", "Lur/a;", "<init>", "()V", "Lyr/x$a;", "input", "Lur/a$a;", "a", "(Lyr/x$a;)Lur/a$a;", "b", "(Lyr/x;)Lur/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements ModelMapper<HawkeyeRawPinTabBarContent, HawkeyeManagePinContent> {
    private final HawkeyeManagePinContent.HawkeyePinChangeMessage a(HawkeyeRawPinTabBarContent.PinResetAlertRawContent input) {
        String title;
        String message;
        String buttonTitle;
        String messageAccessibility;
        String str = StringUtils.EMPTY;
        if (input == null || (title = input.getTitle()) == null) {
            title = StringUtils.EMPTY;
        }
        if (input == null || (message = input.getMessage()) == null) {
            message = StringUtils.EMPTY;
        }
        if (input == null || (buttonTitle = input.getButtonTitle()) == null) {
            buttonTitle = StringUtils.EMPTY;
        }
        if (input != null && (messageAccessibility = input.getMessageAccessibility()) != null) {
            str = messageAccessibility;
        }
        return new HawkeyeManagePinContent.HawkeyePinChangeMessage(title, message, buttonTitle, str);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeManagePinContent map(@NotNull HawkeyeRawPinTabBarContent input) {
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getResetTitle(), input.getResetTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getCreateOrResetTitle(), input.getCreateOrResetTitleAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getPinRequirements(), input.getPinRequirementsAccessibility());
        HawkeyeRawPinTabBarContent.PinTabBarTextFieldsContent textFields = input.getTextFields();
        String placeholder = textFields != null ? textFields.getPlaceholder() : null;
        HawkeyeRawPinTabBarContent.PinTabBarTextFieldsContent textFields2 = input.getTextFields();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(placeholder, textFields2 != null ? textFields2.getPlaceholderAccessibility() : null);
        HawkeyeRawPinTabBarContent.PinTabBarTextFieldsContent textFields3 = input.getTextFields();
        String confirmPlaceholder = textFields3 != null ? textFields3.getConfirmPlaceholder() : null;
        HawkeyeRawPinTabBarContent.PinTabBarTextFieldsContent textFields4 = input.getTextFields();
        return new HawkeyeManagePinContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, companion.toAccessibilityText(confirmPlaceholder, textFields4 != null ? textFields4.getConfirmPlaceholderAccessibility() : null), companion.toAccessibilityText(input.getResetCta(), input.getResetCtaAccessibility()), companion.toAccessibilityText(input.getUpdateCta(), input.getUpdateCtaAccessibility()), companion.toAccessibilityText(input.getBottomText(), input.getBottomTextAccessibility()), a(input.getResetAlertSuccess()), a(input.getResetAlertPinMismatchError()), a(input.getResetAlertPinFormatError()), a(input.getServiceError()), companion.toAccessibilityText(input.getUpdateLoading(), input.getUpdateLoadingAccessibility()));
    }
}

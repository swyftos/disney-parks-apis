package t30;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyAbstractFloatLabelTextField;", "", "id", "", "a", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyAbstractFloatLabelTextField;I)V", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: t30.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"t30/a$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "Landroid/text/Editable;", "textEditable", "afterTextChanged", "(Landroid/text/Editable;)V", "after", "beforeTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0073a implements TextWatcher {
        final /* synthetic */ int $id;
        final /* synthetic */ ShopDisneyAbstractFloatLabelTextField $textField;
        final /* synthetic */ TextView $textView;
        final /* synthetic */ ShopDisneyAbstractFloatLabelTextField $this_addImageForError;

        C0073a(TextView textView, ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField, int i, ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField2) {
            this.$textView = textView;
            this.$textField = shopDisneyAbstractFloatLabelTextField;
            this.$id = i;
            this.$this_addImageForError = shopDisneyAbstractFloatLabelTextField2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable textEditable) {
            Intrinsics.checkNotNullParameter(textEditable, "textEditable");
            if (Intrinsics.areEqual(this.$textView.getText().toString(), this.$textField.getLabel())) {
                this.$textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                this.$textView.setCompoundDrawablesWithIntrinsicBounds(this.$id, 0, 0, 0);
                this.$textView.setCompoundDrawablePadding(this.$this_addImageForError.getResources().getDimensionPixelOffset(pm.c.margin_2));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }

    public static final void a(ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField, int i) throws IllegalAccessException, NoSuchFieldException {
        Intrinsics.checkNotNullParameter(shopDisneyAbstractFloatLabelTextField, "<this>");
        Field declaredField = ShopDisneyAbstractFloatLabelTextField.class.getDeclaredField("textView");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(shopDisneyAbstractFloatLabelTextField);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) obj;
        textView.addTextChangedListener(new C0073a(textView, shopDisneyAbstractFloatLabelTextField, i, shopDisneyAbstractFloatLabelTextField));
    }
}

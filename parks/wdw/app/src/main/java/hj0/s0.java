package hj0;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00192\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%¨\u0006*"}, d2 = {"Lhj0/s0;", "Lhj0/o0;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;", "_value", "", "o", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextInputType;)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;", "n", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextContentType;)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;", "p", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$TextInput$TextKeyboardType;)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$InputType;)Ljava/lang/String;", "Lsj0/d$c;", "obj", "", "u", "(Lsj0/d$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "x", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseTextInput", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseTextInput", "d", "__updateAdapterOfDatabaseTextInput", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s0 extends o0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<sj0.d.c> __insertAdapterOfDatabaseTextInput;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<sj0.d.c> __deleteAdapterOfDatabaseTextInput;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<sj0.d.c> __updateAdapterOfDatabaseTextInput;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"hj0/s0$a", "Landroidx/room/j;", "Lsj0/d$c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lsj0/d$c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextInputDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/content/component/form/TextInputDao_Impl$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n1#2:249\n*E\n"})
    public static final class a extends androidx.room.j<sj0.d.c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, sj0.d.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.R0(2, entity.getId());
            statement.R0(3, entity.getLabel());
            String hintText = entity.getHintText();
            if (hintText == null) {
                statement.h(4);
            } else {
                statement.R0(4, hintText);
            }
            Boolean required = entity.getRequired();
            Integer numValueOf = required != null ? Integer.valueOf(required.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(5);
            } else {
                statement.f(5, numValueOf.intValue());
            }
            Input.TextInput.TextInputType textInputType = entity.getTextInputType();
            if (textInputType == null) {
                statement.h(6);
            } else {
                statement.R0(6, s0.this.o(textInputType));
            }
            String placeholder = entity.getPlaceholder();
            if (placeholder == null) {
                statement.h(7);
            } else {
                statement.R0(7, placeholder);
            }
            String prefixText = entity.getPrefixText();
            if (prefixText == null) {
                statement.h(8);
            } else {
                statement.R0(8, prefixText);
            }
            Integer maximumCharacterCount = entity.getMaximumCharacterCount();
            if (maximumCharacterCount == null) {
                statement.h(9);
            } else {
                statement.f(9, maximumCharacterCount.intValue());
            }
            Input.TextInput.TextContentType textContentType = entity.getTextContentType();
            if (textContentType == null) {
                statement.h(10);
            } else {
                statement.R0(10, s0.this.n(textContentType));
            }
            Input.TextInput.TextKeyboardType keyboardType = entity.getKeyboardType();
            if (keyboardType == null) {
                statement.h(11);
            } else {
                statement.R0(11, s0.this.p(keyboardType));
            }
            statement.R0(12, s0.this.m(entity.getInputType()));
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseTextInput` (`parentSectionId`,`id`,`label`,`hintText`,`required`,`textInputType`,`placeholder`,`prefixText`,`maximumCharacterCount`,`textContentType`,`keyboardType`,`inputType`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"hj0/s0$b", "Landroidx/room/h;", "Lsj0/d$c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lsj0/d$c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<sj0.d.c> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, sj0.d.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.R0(1, entity.getId());
            statement.f(2, entity.getParentSectionId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseTextInput` WHERE `id` = ? AND `parentSectionId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"hj0/s0$c", "Landroidx/room/h;", "Lsj0/d$c;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lsj0/d$c;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextInputDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/content/component/form/TextInputDao_Impl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n1#2:249\n*E\n"})
    public static final class c extends androidx.room.h<sj0.d.c> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, sj0.d.c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.R0(2, entity.getId());
            statement.R0(3, entity.getLabel());
            String hintText = entity.getHintText();
            if (hintText == null) {
                statement.h(4);
            } else {
                statement.R0(4, hintText);
            }
            Boolean required = entity.getRequired();
            Integer numValueOf = required != null ? Integer.valueOf(required.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(5);
            } else {
                statement.f(5, numValueOf.intValue());
            }
            Input.TextInput.TextInputType textInputType = entity.getTextInputType();
            if (textInputType == null) {
                statement.h(6);
            } else {
                statement.R0(6, s0.this.o(textInputType));
            }
            String placeholder = entity.getPlaceholder();
            if (placeholder == null) {
                statement.h(7);
            } else {
                statement.R0(7, placeholder);
            }
            String prefixText = entity.getPrefixText();
            if (prefixText == null) {
                statement.h(8);
            } else {
                statement.R0(8, prefixText);
            }
            Integer maximumCharacterCount = entity.getMaximumCharacterCount();
            if (maximumCharacterCount == null) {
                statement.h(9);
            } else {
                statement.f(9, maximumCharacterCount.intValue());
            }
            Input.TextInput.TextContentType textContentType = entity.getTextContentType();
            if (textContentType == null) {
                statement.h(10);
            } else {
                statement.R0(10, s0.this.n(textContentType));
            }
            Input.TextInput.TextKeyboardType keyboardType = entity.getKeyboardType();
            if (keyboardType == null) {
                statement.h(11);
            } else {
                statement.R0(11, s0.this.p(keyboardType));
            }
            statement.R0(12, s0.this.m(entity.getInputType()));
            statement.R0(13, entity.getId());
            statement.f(14, entity.getParentSectionId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseTextInput` SET `parentSectionId` = ?,`id` = ?,`label` = ?,`hintText` = ?,`required` = ?,`textInputType` = ?,`placeholder` = ?,`prefixText` = ?,`maximumCharacterCount` = ?,`textContentType` = ?,`keyboardType` = ?,`inputType` = ? WHERE `id` = ? AND `parentSectionId` = ?";
        }
    }

    /* JADX INFO: renamed from: hj0.s0$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lhj0/s0$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[Input.TextInput.TextInputType.values().length];
            try {
                iArr[Input.TextInput.TextInputType.Singleline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Input.TextInput.TextInputType.Multiline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[Input.TextInput.TextContentType.values().length];
            try {
                iArr2[Input.TextInput.TextContentType.Name.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.NamePrefix.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.GivenName.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.MiddleName.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.FamilyName.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.NameSuffix.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.Nickname.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.JobTitle.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.OrganizationName.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.Location.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.FullStreetAddress.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.StreetAddressLine1.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.StreetAddressLine2.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.AddressCity.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.AddressState.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.AddressCityAndState.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.Sublocality.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.CountryName.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.PostalCode.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.TelephoneNumber.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.EmailAddress.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.URL.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.CreditCardNumber.ordinal()] = 23;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.Username.ordinal()] = 24;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.Password.ordinal()] = 25;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.NewPassword.ordinal()] = 26;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[Input.TextInput.TextContentType.OneTimeCode.ordinal()] = 27;
            } catch (NoSuchFieldError unused29) {
            }
            b = iArr2;
            int[] iArr3 = new int[Input.TextInput.TextKeyboardType.values().length];
            try {
                iArr3[Input.TextInput.TextKeyboardType.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.AsciiCapable.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.NumbersAndPunctuation.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.NumberPad.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.PhonePad.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.NamePhonePad.ordinal()] = 7;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.EmailAddress.ordinal()] = 8;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.DecimalPad.ordinal()] = 9;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.Twitter.ordinal()] = 10;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr3[Input.TextInput.TextKeyboardType.WebSearch.ordinal()] = 11;
            } catch (NoSuchFieldError unused40) {
            }
            c = iArr3;
            int[] iArr4 = new int[Input.InputType.values().length];
            try {
                iArr4[Input.InputType.SelectInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr4[Input.InputType.OptionPickerInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr4[Input.InputType.DatePickerInput.ordinal()] = 3;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr4[Input.InputType.TextInput.ordinal()] = 4;
            } catch (NoSuchFieldError unused44) {
            }
            d = iArr4;
        }
    }

    public s0(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseTextInput = new a();
        this.__deleteAdapterOfDatabaseTextInput = new b();
        this.__updateAdapterOfDatabaseTextInput = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(Input.InputType _value) throws NoWhenBranchMatchedException {
        int i = e.d[_value.ordinal()];
        if (i == 1) {
            return "SelectInput";
        }
        if (i == 2) {
            return "OptionPickerInput";
        }
        if (i == 3) {
            return "DatePickerInput";
        }
        if (i == 4) {
            return "TextInput";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String n(Input.TextInput.TextContentType _value) throws NoWhenBranchMatchedException {
        switch (e.b[_value.ordinal()]) {
            case 1:
                return "Name";
            case 2:
                return "NamePrefix";
            case 3:
                return "GivenName";
            case 4:
                return "MiddleName";
            case 5:
                return "FamilyName";
            case 6:
                return "NameSuffix";
            case 7:
                return "Nickname";
            case 8:
                return "JobTitle";
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                return "OrganizationName";
            case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
                return "Location";
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
                return "FullStreetAddress";
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                return "StreetAddressLine1";
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                return "StreetAddressLine2";
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                return "AddressCity";
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED /* 15 */:
                return "AddressState";
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
                return "AddressCityAndState";
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                return "Sublocality";
            case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                return "CountryName";
            case 19:
                return "PostalCode";
            case 20:
                return "TelephoneNumber";
            case 21:
                return "EmailAddress";
            case 22:
                return "URL";
            case 23:
                return "CreditCardNumber";
            case 24:
                return "Username";
            case 25:
                return "Password";
            case 26:
                return "NewPassword";
            case 27:
                return "OneTimeCode";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String o(Input.TextInput.TextInputType _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "Singleline";
        }
        if (i == 2) {
            return "Multiline";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String p(Input.TextInput.TextKeyboardType _value) throws NoWhenBranchMatchedException {
        switch (e.c[_value.ordinal()]) {
            case 1:
                return "Default";
            case 2:
                return "AsciiCapable";
            case 3:
                return "NumbersAndPunctuation";
            case 4:
                return "URL";
            case 5:
                return "NumberPad";
            case 6:
                return "PhonePad";
            case 7:
                return "NamePhonePad";
            case 8:
                return "EmailAddress";
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                return "DecimalPad";
            case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
                return "Twitter";
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
                return "WebSearch";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(s0 s0Var, sj0.d.c cVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return s0Var.__insertAdapterOfDatabaseTextInput.insertAndReturnId(bVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(s0 s0Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return s0Var.__insertAdapterOfDatabaseTextInput.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y(s0 s0Var, sj0.d.c cVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return s0Var.__updateAdapterOfDatabaseTextInput.handle(bVar, cVar);
    }

    @Override // cj0.k
    @Nullable
    public Object a(@NotNull final List<sj0.d.c> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: hj0.r0
            public final Object invoke(Object obj) {
                return s0.w(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // cj0.k
    @Nullable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final sj0.d.c cVar, @NotNull Continuation<? super Long> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: hj0.p0
            public final Object invoke(Object obj) {
                return Long.valueOf(s0.v(this.a, cVar, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // cj0.k
    @Nullable
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final sj0.d.c cVar, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.h(this.__db, false, true, new Function1() { // from class: hj0.q0
            public final Object invoke(Object obj) {
                return Integer.valueOf(s0.y(this.a, cVar, (q9.b) obj));
            }
        }, continuation);
    }
}

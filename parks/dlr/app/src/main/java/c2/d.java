package c2;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\"6\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007\"\u001e\u0010\f\u001a\u00020\u0002*\u00020\u00018@X\u0080\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0004\u0010\t¨\u0006\r"}, d2 = {"Ljava/util/HashMap;", "Lc2/p;", "", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "getAndroidAutofillTypes$annotations", "()V", "androidAutofillTypes", "(Lc2/p;)Ljava/lang/String;", "getAndroidType$annotations", "(Lc2/p;)V", "androidType", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAutofillType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillType.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillType_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final HashMap<p, String> f10257a = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(p.EmailAddress, "emailAddress"), TuplesKt.to(p.Username, "username"), TuplesKt.to(p.Password, "password"), TuplesKt.to(p.NewUsername, "newUsername"), TuplesKt.to(p.NewPassword, "newPassword"), TuplesKt.to(p.PostalAddress, "postalAddress"), TuplesKt.to(p.PostalCode, "postalCode"), TuplesKt.to(p.CreditCardNumber, "creditCardNumber"), TuplesKt.to(p.CreditCardSecurityCode, "creditCardSecurityCode"), TuplesKt.to(p.CreditCardExpirationDate, "creditCardExpirationDate"), TuplesKt.to(p.CreditCardExpirationMonth, "creditCardExpirationMonth"), TuplesKt.to(p.CreditCardExpirationYear, "creditCardExpirationYear"), TuplesKt.to(p.CreditCardExpirationDay, "creditCardExpirationDay"), TuplesKt.to(p.AddressCountry, "addressCountry"), TuplesKt.to(p.AddressRegion, "addressRegion"), TuplesKt.to(p.AddressLocality, "addressLocality"), TuplesKt.to(p.AddressStreet, "streetAddress"), TuplesKt.to(p.AddressAuxiliaryDetails, "extendedAddress"), TuplesKt.to(p.PostalCodeExtended, "extendedPostalCode"), TuplesKt.to(p.PersonFullName, "personName"), TuplesKt.to(p.PersonFirstName, "personGivenName"), TuplesKt.to(p.PersonLastName, "personFamilyName"), TuplesKt.to(p.PersonMiddleName, "personMiddleName"), TuplesKt.to(p.PersonMiddleInitial, "personMiddleInitial"), TuplesKt.to(p.PersonNamePrefix, "personNamePrefix"), TuplesKt.to(p.PersonNameSuffix, "personNameSuffix"), TuplesKt.to(p.PhoneNumber, "phoneNumber"), TuplesKt.to(p.PhoneNumberDevice, "phoneNumberDevice"), TuplesKt.to(p.PhoneCountryCode, "phoneCountryCode"), TuplesKt.to(p.PhoneNumberNational, "phoneNational"), TuplesKt.to(p.Gender, "gender"), TuplesKt.to(p.BirthDateFull, "birthDateFull"), TuplesKt.to(p.BirthDateDay, "birthDateDay"), TuplesKt.to(p.BirthDateMonth, "birthDateMonth"), TuplesKt.to(p.BirthDateYear, "birthDateYear"), TuplesKt.to(p.SmsOtpCode, "smsOTPCode")});

    @NotNull
    public static final String a(@NotNull p pVar) {
        String str = f10257a.get(pVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }
}

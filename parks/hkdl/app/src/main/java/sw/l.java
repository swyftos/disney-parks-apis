package sw;

import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.fnf.AccessClassificationType;
import com.disney.wdpro.service.model.fnf.GroupClassificationType;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class l {
    private AccessClassificationType accessClassification;
    private int age;
    private uw.f ageGroup;
    private Avatar avatar;
    private String avatarId;
    private List<GuestDTO.EmailDTO> emails;
    private uw.f firstName;
    private GroupClassificationType groupClassification;
    private String groupClassificationDescription;
    private String groupId;
    private String guestId;
    private String guestType;
    private uw.f guid;
    private uw.f lastName;
    private List<GuestDTO.PhoneDTO> phones;
    private String profileHref;
    private uw.f swid;
    private final String userSwid;
    private final uw.f xid;

    public l(uw.f fVar, String str) {
        this.xid = fVar;
        this.userSwid = str;
    }

    public void A(GroupClassificationType groupClassificationType) {
        this.groupClassification = groupClassificationType;
    }

    public void B(String str) {
        this.groupClassificationDescription = str;
    }

    public void C(String str) {
        this.groupId = str;
    }

    public void D(String str) {
        this.guestId = str;
    }

    public void E(String str) {
        this.guestType = str;
    }

    public void F(uw.f fVar) {
        this.guid = fVar;
    }

    public void G(uw.f fVar) {
        this.lastName = fVar;
    }

    public void H(List<GuestDTO.PhoneDTO> list) {
        this.phones = list;
    }

    public void I(String str) {
        this.profileHref = str;
    }

    public void J(uw.f fVar) {
        this.swid = fVar;
    }

    public AccessClassificationType a() {
        return this.accessClassification;
    }

    public int b() {
        return this.age;
    }

    public uw.f c() {
        return this.ageGroup;
    }

    public Avatar d() {
        return this.avatar;
    }

    public String e() {
        return this.avatarId;
    }

    public List<GuestDTO.EmailDTO> f() {
        return this.emails;
    }

    public uw.f g() {
        return this.firstName;
    }

    public GroupClassificationType h() {
        return this.groupClassification;
    }

    public String i() {
        return this.groupClassificationDescription;
    }

    public String j() {
        return this.groupId;
    }

    public String k() {
        return this.guestId;
    }

    public String l() {
        return this.guestType;
    }

    public uw.f m() {
        return this.guid;
    }

    public uw.f n() {
        return this.lastName;
    }

    public List<GuestDTO.PhoneDTO> o() {
        return this.phones;
    }

    public String p() {
        return this.profileHref;
    }

    public uw.f q() {
        return this.swid;
    }

    public String r() {
        return this.userSwid;
    }

    public uw.f s() {
        return this.xid;
    }

    public void t(AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    public void u(int i) {
        this.age = i;
    }

    public void v(uw.f fVar) {
        this.ageGroup = fVar;
    }

    public void w(Avatar avatar) {
        this.avatar = avatar;
    }

    public void x(String str) {
        this.avatarId = str;
    }

    public void y(List<GuestDTO.EmailDTO> list) {
        this.emails = list;
    }

    public void z(uw.f fVar) {
        this.firstName = fVar;
    }
}

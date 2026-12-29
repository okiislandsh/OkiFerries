package jp.okiislandsh.oki.schedule.util;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/** データの船名が増減しても対応できるようにjsonにcategoryを追加し、それに対応するenum</br>
 * 2026/12 add メモ：FilterCategory.jsonみたいなものでもいいのかも。それならデータによってフィルタボタンを動的に作れる。 */
public enum CATEGORY implements Parcelable {
    KISEN_FERRY("汽船フェリー", "Kisen-Ferries", "汽船フェリー", "KisenFerry"),
    KISEN_FAST("汽船高速船", "Kisen-Fast-Ferries", "レインボー", "Rainbow"),
    NAIKOU_DOZEN("内航船どうぜん", "Ferry Shirashima", "どうぜん", "Dozen"),
    NAIKOU_ISOKAZE("内航船いそかぜ", "Rainbow Jet", "いそかぜ", "Isokaze"),
    OTHER("その他", "Other", "その他", "Other"),
    ;
    public final @NonNull String category_ja;
    public final @NonNull String category_en;
    public final @NonNull String shortName;
    public final @NonNull String shortNameEn;

    CATEGORY(@NonNull String category_ja, @NonNull String category_en, @NonNull String shortName, @NonNull String shortNameEn){
        this.category_ja = category_ja;
        this.category_en = category_en;
        this.shortName = shortName;
        this.shortNameEn = shortNameEn;
    }
    public static @NonNull CATEGORY of(@NonNull String category){
        for(CATEGORY ret : values()){
            if(ret.category_ja.equals(category) || ret.category_en.equals(category) || ret.shortName.equals(category) || ret.shortNameEn.equals(category)){
                return ret;
            }
        }
        return OTHER;
    }
    /** 抽出0件の時に、空の時刻表のヘッダとなる船名 */
    public @NonNull SHIP[] toShips(){
        switch (this){
            case KISEN_FERRY:
                return new SHIP[]{SHIP.KUNIGA, SHIP.OKI, SHIP.SHIRASHIMA, SHIP.SHIGESA};
            case KISEN_FAST:
                return new SHIP[]{SHIP.RAINBOW};
            case NAIKOU_DOZEN:
                return new SHIP[]{SHIP.DOZEN};
            case NAIKOU_ISOKAZE:
                return new SHIP[]{SHIP.ISOKAZE};
            case OTHER:
            default:
                return new SHIP[0];
        }
    }
    /*** 船名からカテゴリを推察</br>
     * category未設定のフォールバック */
    public static @NonNull CATEGORY detect(@Nullable SHIP ship){
        if(ship==null)
            return OTHER;
        switch (ship) {
            case KUNIGA:
            case OKI:
            case SHIRASHIMA:
            case SHIGESA:
                return KISEN_FERRY;
            case RAINBOW: return KISEN_FAST;
            case DOZEN: return NAIKOU_DOZEN;
            case ISOKAZE: return NAIKOU_ISOKAZE;
            default: return OTHER;
        }
    }
    public int toSerialize(){
        return this.ordinal();
    }
    public static @NonNull CATEGORY parse(int serialValue){
        final @NonNull CATEGORY[] values = CATEGORY.values();
        if(serialValue < 0 || values.length <= serialValue){
            return CATEGORY.OTHER;
        }
        return values[serialValue];
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(toSerialize());
    }

    public static final Creator<CATEGORY> CREATOR = new Creator<CATEGORY>() {
        @Override
        public CATEGORY createFromParcel(Parcel source) {
            return parse(source.readInt());
        }
        @Override
        public CATEGORY[] newArray(int size) {
            return new CATEGORY[size];
        }
    };

}

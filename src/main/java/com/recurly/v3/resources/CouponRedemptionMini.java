/**
 * This file is automatically created by Recurly's OpenAPI generation process and thus any edits you
 * make by hand will be lost. If you wish to make a change to this file, please create a Github
 * issue explaining the changes you need and we will usher them to the appropriate places.
 */
package com.recurly.v3.resources;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.recurly.v3.Constants;
import com.recurly.v3.Resource;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

public class CouponRedemptionMini extends Resource {

  @SerializedName("coupon")
  @Expose
  private CouponMini coupon;

  /** Created at */
  @SerializedName("created_at")
  @Expose
  private ZonedDateTime createdAt;

  /**
   * The end of the current discount period for a draw_down application mode coupon with a
   * time-limited duration. Null when the coupon does not use the draw_down application mode with a
   * time-limited duration.
   */
  @SerializedName("discount_period_ends_at")
  @Expose
  private ZonedDateTime discountPeriodEndsAt;

  /**
   * The amount that was discounted upon the application of the coupon, formatted with the currency.
   */
  @SerializedName("discounted")
  @Expose
  private BigDecimal discounted;

  /** Coupon Redemption ID */
  @SerializedName("id")
  @Expose
  private String id;

  /** Will always be `coupon`. */
  @SerializedName("object")
  @Expose
  private String object;

  /**
   * The remaining discount budget of a draw_down application mode coupon, formatted with the
   * currency. Null when the coupon does not use the draw_down application mode or its budget resets
   * each billing period.
   */
  @SerializedName("remaining_discount")
  @Expose
  private BigDecimal remainingDiscount;

  @SerializedName("remaining_duration")
  @Expose
  private CouponRedemptionRemainingDuration remainingDuration;

  /** Coupon Redemption state */
  @SerializedName("state")
  @Expose
  private Constants.ActiveState state;

  public CouponMini getCoupon() {
    return this.coupon;
  }

  /**
   * @param coupon
   */
  public void setCoupon(final CouponMini coupon) {
    this.coupon = coupon;
  }

  /** Created at */
  public ZonedDateTime getCreatedAt() {
    return this.createdAt;
  }

  /**
   * @param createdAt Created at
   */
  public void setCreatedAt(final ZonedDateTime createdAt) {
    this.createdAt = createdAt;
  }

  /**
   * The end of the current discount period for a draw_down application mode coupon with a
   * time-limited duration. Null when the coupon does not use the draw_down application mode with a
   * time-limited duration.
   */
  public ZonedDateTime getDiscountPeriodEndsAt() {
    return this.discountPeriodEndsAt;
  }

  /**
   * @param discountPeriodEndsAt The end of the current discount period for a draw_down application
   *     mode coupon with a time-limited duration. Null when the coupon does not use the draw_down
   *     application mode with a time-limited duration.
   */
  public void setDiscountPeriodEndsAt(final ZonedDateTime discountPeriodEndsAt) {
    this.discountPeriodEndsAt = discountPeriodEndsAt;
  }

  /**
   * The amount that was discounted upon the application of the coupon, formatted with the currency.
   */
  public BigDecimal getDiscounted() {
    return this.discounted;
  }

  /**
   * @param discounted The amount that was discounted upon the application of the coupon, formatted
   *     with the currency.
   */
  public void setDiscounted(final BigDecimal discounted) {
    this.discounted = discounted;
  }

  /** Coupon Redemption ID */
  public String getId() {
    return this.id;
  }

  /**
   * @param id Coupon Redemption ID
   */
  public void setId(final String id) {
    this.id = id;
  }

  /** Will always be `coupon`. */
  public String getObject() {
    return this.object;
  }

  /**
   * @param object Will always be `coupon`.
   */
  public void setObject(final String object) {
    this.object = object;
  }

  /**
   * The remaining discount budget of a draw_down application mode coupon, formatted with the
   * currency. Null when the coupon does not use the draw_down application mode or its budget resets
   * each billing period.
   */
  public BigDecimal getRemainingDiscount() {
    return this.remainingDiscount;
  }

  /**
   * @param remainingDiscount The remaining discount budget of a draw_down application mode coupon,
   *     formatted with the currency. Null when the coupon does not use the draw_down application
   *     mode or its budget resets each billing period.
   */
  public void setRemainingDiscount(final BigDecimal remainingDiscount) {
    this.remainingDiscount = remainingDiscount;
  }

  public CouponRedemptionRemainingDuration getRemainingDuration() {
    return this.remainingDuration;
  }

  /**
   * @param remainingDuration
   */
  public void setRemainingDuration(final CouponRedemptionRemainingDuration remainingDuration) {
    this.remainingDuration = remainingDuration;
  }

  /** Coupon Redemption state */
  public Constants.ActiveState getState() {
    return this.state;
  }

  /**
   * @param state Coupon Redemption state
   */
  public void setState(final Constants.ActiveState state) {
    this.state = state;
  }
}

/**
 * This file is automatically created by Recurly's OpenAPI generation process
 * and thus any edits you make by hand will be lost. If you wish to make a
 * change to this file, please create a Github issue explaining the changes you
 * need and we will usher them to the appropriate places.
 */
package com.recurly.v3;

import com.google.gson.reflect.TypeToken;
import com.recurly.v3.requests.*;
import com.recurly.v3.resources.*;
import com.recurly.v3.queryparams.*;
import java.time.ZonedDateTime;

import java.lang.reflect.Type;
import java.util.HashMap;

public class Client extends BaseClient {
  public static final String API_VERSION = "v2021-02-25";

  public Client(final String apiKey) {
    super(apiKey);
  }

  public Client(final String apiKey, final ClientOptions clientOptions) {
    super(apiKey, clientOptions);
  }


  /**
   * List sites
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_sites">list_sites api documentation</a>
     * @return A list of sites.
   */
  public Pager<Site> listSites() {
    return listSites(new ListSitesParams());
  }

  /**
   * List sites
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_sites">list_sites api documentation</a>
   * @param queryParams The {@link ListSitesParams} for this endpoint.
     * @return A list of sites.
   */
  public Pager<Site> listSites(ListSitesParams queryParams) {
    final String url = "/sites";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListSitesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Site.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List sites
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_sites">list_sites api documentation</a>
   * @param queryParams The {@link ListSitesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of sites.
   */
  public Pager<Site> listSites(ListSitesParams queryParams, RequestOptions options) {
    final String url = "/sites";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListSitesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Site.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_site">get_site api documentation</a>
   * @param siteId Site ID or subdomain. For ID no prefix is used e.g. `e28zov4fw0v2`. For subdomain use prefix `subdomain-`, e.g. `subdomain-recurly`.
     * @return A site.
   */
  public Site getSite(String siteId) {
    final String url = "/sites/{site_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("site_id", siteId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Site.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_site">get_site api documentation</a>
   * @param siteId Site ID or subdomain. For ID no prefix is used e.g. `e28zov4fw0v2`. For subdomain use prefix `subdomain-`, e.g. `subdomain-recurly`.
   * @param options The {@link RequestOptions} for this request.
     * @return A site.
   */
  public Site getSite(String siteId, RequestOptions options) {
    final String url = "/sites/{site_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("site_id", siteId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Site.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List a site's accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_accounts">list_accounts api documentation</a>
     * @return A list of the site's accounts.
   */
  public Pager<Account> listAccounts() {
    return listAccounts(new ListAccountsParams());
  }

  /**
   * List a site's accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_accounts">list_accounts api documentation</a>
   * @param queryParams The {@link ListAccountsParams} for this endpoint.
     * @return A list of the site's accounts.
   */
  public Pager<Account> listAccounts(ListAccountsParams queryParams) {
    final String url = "/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Account.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_accounts">list_accounts api documentation</a>
   * @param queryParams The {@link ListAccountsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's accounts.
   */
  public Pager<Account> listAccounts(ListAccountsParams queryParams, RequestOptions options) {
    final String url = "/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Account.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_account">create_account api documentation</a>
   * @param body The body of the request.
     * @return An account.
   */
  public Account createAccount(AccountCreate body) {
    final String url = "/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_account">create_account api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An account.
   */
  public Account createAccount(AccountCreate body, RequestOptions options) {
    final String url = "/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account">get_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return An account.
   */
  public Account getAccount(String accountId) {
    final String url = "/accounts/{account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account">get_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return An account.
   */
  public Account getAccount(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_account">update_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return An account.
   */
  public Account updateAccount(String accountId, AccountUpdate body) {
    final String url = "/accounts/{account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_account">update_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An account.
   */
  public Account updateAccount(String accountId, AccountUpdate body, RequestOptions options) {
    final String url = "/accounts/{account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Deactivate an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_account">deactivate_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return An account.
   */
  public Account deactivateAccount(String accountId) {
    return deactivateAccount(accountId, new DeactivateAccountParams());
  }

  /**
   * Deactivate an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_account">deactivate_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link DeactivateAccountParams} for this endpoint.
     * @return An account.
   */
  public Account deactivateAccount(String accountId, DeactivateAccountParams queryParams) {
    final String url = "/accounts/{account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new DeactivateAccountParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("DELETE", path, paramsMap, returnType);
  }

  /**
   * Deactivate an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_account">deactivate_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link DeactivateAccountParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return An account.
   */
  public Account deactivateAccount(String accountId, DeactivateAccountParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new DeactivateAccountParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("DELETE", path, paramsMap, options, returnType);
  }

  /**
   * Redact an account (GDPR Right to Erasure)
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/redact_account">redact_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return Account has been accepted for redaction and will be processed asynchronously.
   */
  public Account redactAccount(String accountId) {
    final String url = "/accounts/{account_id}/redact";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Redact an account (GDPR Right to Erasure)
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/redact_account">redact_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return Account has been accepted for redaction and will be processed asynchronously.
   */
  public Account redactAccount(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/redact";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Fetch an account's acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_acquisition">get_account_acquisition api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return An account's acquisition data.
   */
  public AccountAcquisition getAccountAcquisition(String accountId) {
    final String url = "/accounts/{account_id}/acquisition";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountAcquisition.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an account's acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_acquisition">get_account_acquisition api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return An account's acquisition data.
   */
  public AccountAcquisition getAccountAcquisition(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/acquisition";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountAcquisition.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an account's acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_account_acquisition">update_account_acquisition api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return An account's updated acquisition data.
   */
  public AccountAcquisition updateAccountAcquisition(String accountId, AccountAcquisitionUpdate body) {
    final String url = "/accounts/{account_id}/acquisition";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountAcquisition.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an account's acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_account_acquisition">update_account_acquisition api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An account's updated acquisition data.
   */
  public AccountAcquisition updateAccountAcquisition(String accountId, AccountAcquisitionUpdate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/acquisition";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountAcquisition.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove an account's acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_account_acquisition">remove_account_acquisition api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   */
  public void removeAccountAcquisition(String accountId) {
    final String url = "/accounts/{account_id}/acquisition";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Remove an account's acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_account_acquisition">remove_account_acquisition api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeAccountAcquisition(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/acquisition";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * Reactivate an inactive account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_account">reactivate_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return An account.
   */
  public Account reactivateAccount(String accountId) {
    final String url = "/accounts/{account_id}/reactivate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Reactivate an inactive account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_account">reactivate_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return An account.
   */
  public Account reactivateAccount(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/reactivate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Account.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Fetch an account's balance and past due status
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_balance">get_account_balance api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return An account's balance.
   */
  public AccountBalance getAccountBalance(String accountId) {
    final String url = "/accounts/{account_id}/balance";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountBalance.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an account's balance and past due status
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_balance">get_account_balance api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return An account's balance.
   */
  public AccountBalance getAccountBalance(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/balance";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountBalance.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Fetch an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_billing_info">get_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return An account's billing information.
   */
  public BillingInfo getBillingInfo(String accountId) {
    final String url = "/accounts/{account_id}/billing_info";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_billing_info">get_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return An account's billing information.
   */
  public BillingInfo getBillingInfo(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_info";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Set an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_billing_info">update_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Updated billing information.
   */
  public BillingInfo updateBillingInfo(String accountId, BillingInfoCreate body) {
    final String url = "/accounts/{account_id}/billing_info";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Set an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_billing_info">update_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Updated billing information.
   */
  public BillingInfo updateBillingInfo(String accountId, BillingInfoCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_info";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_billing_info">remove_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   */
  public void removeBillingInfo(String accountId) {
    final String url = "/accounts/{account_id}/billing_info";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Remove an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_billing_info">remove_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeBillingInfo(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_info";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * Verify an account's credit card billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_info">verify_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfo(String accountId) {
    final String url = "/accounts/{account_id}/billing_info/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, returnType);
  }

  /**
   * Verify an account's credit card billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_info">verify_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfo(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_info/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, options, returnType);
  }

  /**
   * Verify an account's credit card billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_info">verify_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfo(String accountId, BillingInfoVerify body) {
    final String url = "/accounts/{account_id}/billing_info/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Verify an account's credit card billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_info">verify_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfo(String accountId, BillingInfoVerify body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_info/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Verify an account's credit card billing cvv
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_info_cvv">verify_billing_info_cvv api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfoCvv(String accountId, BillingInfoVerifyCVV body) {
    final String url = "/accounts/{account_id}/billing_info/verify_cvv";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Verify an account's credit card billing cvv
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_info_cvv">verify_billing_info_cvv api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfoCvv(String accountId, BillingInfoVerifyCVV body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_info/verify_cvv";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Get the list of billing information associated with an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_billing_infos">list_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the the billing information for an account's
   */
  public Pager<BillingInfo> listBillingInfos(String accountId) {
    return listBillingInfos(accountId, new ListBillingInfosParams());
  }

  /**
   * Get the list of billing information associated with an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_billing_infos">list_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListBillingInfosParams} for this endpoint.
     * @return A list of the the billing information for an account's
   */
  public Pager<BillingInfo> listBillingInfos(String accountId, ListBillingInfosParams queryParams) {
    final String url = "/accounts/{account_id}/billing_infos";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListBillingInfosParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, BillingInfo.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Get the list of billing information associated with an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_billing_infos">list_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListBillingInfosParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the billing information for an account's
   */
  public Pager<BillingInfo> listBillingInfos(String accountId, ListBillingInfosParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListBillingInfosParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, BillingInfo.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Add new billing information on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_billing_info">create_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Updated billing information.
   */
  public BillingInfo createBillingInfo(String accountId, BillingInfoCreate body) {
    final String url = "/accounts/{account_id}/billing_infos";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Add new billing information on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_billing_info">create_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Updated billing information.
   */
  public BillingInfo createBillingInfo(String accountId, BillingInfoCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a billing info
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_a_billing_info">get_a_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
     * @return A billing info.
   */
  public BillingInfo getABillingInfo(String accountId, String billingInfoId) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a billing info
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_a_billing_info">get_a_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param options The {@link RequestOptions} for this request.
     * @return A billing info.
   */
  public BillingInfo getABillingInfo(String accountId, String billingInfoId, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_a_billing_info">update_a_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param body The body of the request.
     * @return Updated billing information.
   */
  public BillingInfo updateABillingInfo(String accountId, String billingInfoId, BillingInfoCreate body) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_a_billing_info">update_a_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Updated billing information.
   */
  public BillingInfo updateABillingInfo(String accountId, String billingInfoId, BillingInfoCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BillingInfo.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_a_billing_info">remove_a_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   */
  public void removeABillingInfo(String accountId, String billingInfoId) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Remove an account's billing information
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_a_billing_info">remove_a_billing_info api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeABillingInfo(String accountId, String billingInfoId, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * Verify a billing information's credit card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_infos">verify_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfos(String accountId, String billingInfoId) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, returnType);
  }

  /**
   * Verify a billing information's credit card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_infos">verify_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param options The {@link RequestOptions} for this request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfos(String accountId, String billingInfoId, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, options, returnType);
  }

  /**
   * Verify a billing information's credit card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_infos">verify_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param body The body of the request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfos(String accountId, String billingInfoId, BillingInfoVerify body) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Verify a billing information's credit card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_infos">verify_billing_infos api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfos(String accountId, String billingInfoId, BillingInfoVerify body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}/verify";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Verify a billing information's credit card cvv
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_infos_cvv">verify_billing_infos_cvv api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param body The body of the request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfosCvv(String accountId, String billingInfoId, BillingInfoVerifyCVV body) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}/verify_cvv";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Verify a billing information's credit card cvv
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/verify_billing_infos_cvv">verify_billing_infos_cvv api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param billingInfoId Billing Info ID. Can ONLY be used for sites utilizing the Wallet feature.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Transaction information from verify.
   */
  public Transaction verifyBillingInfosCvv(String accountId, String billingInfoId, BillingInfoVerifyCVV body, RequestOptions options) {
    final String url = "/accounts/{account_id}/billing_infos/{billing_info_id}/verify_cvv";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("billing_info_id", billingInfoId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List the coupon redemptions for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_coupon_redemptions">list_account_coupon_redemptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the the coupon redemptions on an account.
   */
  public Pager<CouponRedemption> listAccountCouponRedemptions(String accountId) {
    return listAccountCouponRedemptions(accountId, new ListAccountCouponRedemptionsParams());
  }

  /**
   * List the coupon redemptions for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_coupon_redemptions">list_account_coupon_redemptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountCouponRedemptionsParams} for this endpoint.
     * @return A list of the the coupon redemptions on an account.
   */
  public Pager<CouponRedemption> listAccountCouponRedemptions(String accountId, ListAccountCouponRedemptionsParams queryParams) {
    final String url = "/accounts/{account_id}/coupon_redemptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountCouponRedemptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the coupon redemptions for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_coupon_redemptions">list_account_coupon_redemptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountCouponRedemptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the coupon redemptions on an account.
   */
  public Pager<CouponRedemption> listAccountCouponRedemptions(String accountId, ListAccountCouponRedemptionsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/coupon_redemptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountCouponRedemptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the coupon redemptions that are active on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_active_coupon_redemptions">list_active_coupon_redemptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return Active coupon redemptions on an account.
   */
  public Pager<CouponRedemption> listActiveCouponRedemptions(String accountId) {
    final String url = "/accounts/{account_id}/coupon_redemptions/active";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List the coupon redemptions that are active on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_active_coupon_redemptions">list_active_coupon_redemptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return Active coupon redemptions on an account.
   */
  public Pager<CouponRedemption> listActiveCouponRedemptions(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/coupon_redemptions/active";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * Generate an active coupon redemption on an account or subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_coupon_redemption">create_coupon_redemption api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Returns the new coupon redemption.
   */
  public CouponRedemption createCouponRedemption(String accountId, CouponRedemptionCreate body) {
    final String url = "/accounts/{account_id}/coupon_redemptions/active";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Generate an active coupon redemption on an account or subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_coupon_redemption">create_coupon_redemption api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new coupon redemption.
   */
  public CouponRedemption createCouponRedemption(String accountId, CouponRedemptionCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/coupon_redemptions/active";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Delete the active coupon redemption from an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_coupon_redemption">remove_coupon_redemption api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return Coupon redemption deleted.
   */
  public CouponRedemption removeCouponRedemption(String accountId) {
    final String url = "/accounts/{account_id}/coupon_redemptions/active";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Delete the active coupon redemption from an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_coupon_redemption">remove_coupon_redemption api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return Coupon redemption deleted.
   */
  public CouponRedemption removeCouponRedemption(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/coupon_redemptions/active";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * Show the coupon redemption
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_coupon_redemption">get_coupon_redemption api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A coupon redemption.
   */
  public CouponRedemption getCouponRedemption(String accountId, String couponRedemptionId) {
    final String url = "/accounts/{account_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Show the coupon redemption
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_coupon_redemption">get_coupon_redemption api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A coupon redemption.
   */
  public CouponRedemption getCouponRedemption(String accountId, String couponRedemptionId, RequestOptions options) {
    final String url = "/accounts/{account_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Delete the coupon redemption
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_coupon_redemption_by_id">remove_coupon_redemption_by_id api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return Coupon redemption deleted.
   */
  public CouponRedemption removeCouponRedemptionById(String accountId, String couponRedemptionId) {
    final String url = "/accounts/{account_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Delete the coupon redemption
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_coupon_redemption_by_id">remove_coupon_redemption_by_id api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return Coupon redemption deleted.
   */
  public CouponRedemption removeCouponRedemptionById(String accountId, String couponRedemptionId, RequestOptions options) {
    final String url = "/accounts/{account_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List an account's credit payments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_credit_payments">list_account_credit_payments api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the account's credit payments.
   */
  public Pager<CreditPayment> listAccountCreditPayments(String accountId) {
    return listAccountCreditPayments(accountId, new ListAccountCreditPaymentsParams());
  }

  /**
   * List an account's credit payments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_credit_payments">list_account_credit_payments api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountCreditPaymentsParams} for this endpoint.
     * @return A list of the account's credit payments.
   */
  public Pager<CreditPayment> listAccountCreditPayments(String accountId, ListAccountCreditPaymentsParams queryParams) {
    final String url = "/accounts/{account_id}/credit_payments";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountCreditPaymentsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CreditPayment.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's credit payments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_credit_payments">list_account_credit_payments api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountCreditPaymentsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the account's credit payments.
   */
  public Pager<CreditPayment> listAccountCreditPayments(String accountId, ListAccountCreditPaymentsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/credit_payments";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountCreditPaymentsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CreditPayment.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List external accounts for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_account">list_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of external accounts on an account.
   */
  public Pager<ExternalAccount> listAccountExternalAccount(String accountId) {
    final String url = "/accounts/{account_id}/external_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalAccount.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List external accounts for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_account">list_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of external accounts on an account.
   */
  public Pager<ExternalAccount> listAccountExternalAccount(String accountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalAccount.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * Create an external account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_account_external_account">create_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return A representation of the created external_account.
   */
  public ExternalAccount createAccountExternalAccount(String accountId, ExternalAccountCreate body) {
    final String url = "/accounts/{account_id}/external_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an external account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_account_external_account">create_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A representation of the created external_account.
   */
  public ExternalAccount createAccountExternalAccount(String accountId, ExternalAccountCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Get an external account for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_external_account">get_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param externalAccountId External account ID, e.g. `s28zov4fw0cb`.
     * @return A external account on an account.
   */
  public ExternalAccount getAccountExternalAccount(String accountId, String externalAccountId) {
    final String url = "/accounts/{account_id}/external_accounts/{external_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("external_account_id", externalAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Get an external account for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_external_account">get_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param externalAccountId External account ID, e.g. `s28zov4fw0cb`.
   * @param options The {@link RequestOptions} for this request.
     * @return A external account on an account.
   */
  public ExternalAccount getAccountExternalAccount(String accountId, String externalAccountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_accounts/{external_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("external_account_id", externalAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an external account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_account_external_account">update_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param externalAccountId External account ID, e.g. `s28zov4fw0cb`.
   * @param body The body of the request.
     * @return A representation of the updated external_account.
   */
  public ExternalAccount updateAccountExternalAccount(String accountId, String externalAccountId, ExternalAccountUpdate body) {
    final String url = "/accounts/{account_id}/external_accounts/{external_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("external_account_id", externalAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an external account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_account_external_account">update_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param externalAccountId External account ID, e.g. `s28zov4fw0cb`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A representation of the updated external_account.
   */
  public ExternalAccount updateAccountExternalAccount(String accountId, String externalAccountId, ExternalAccountUpdate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_accounts/{external_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("external_account_id", externalAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Delete an external account for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/delete_account_external_account">delete_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param externalAccountId External account ID, e.g. `s28zov4fw0cb`.
     * @return Successful Delete
   */
  public ExternalAccount deleteAccountExternalAccount(String accountId, String externalAccountId) {
    final String url = "/accounts/{account_id}/external_accounts/{external_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("external_account_id", externalAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Delete an external account for an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/delete_account_external_account">delete_account_external_account api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param externalAccountId External account ID, e.g. `s28zov4fw0cb`.
   * @param options The {@link RequestOptions} for this request.
     * @return Successful Delete
   */
  public ExternalAccount deleteAccountExternalAccount(String accountId, String externalAccountId, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_accounts/{external_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("external_account_id", externalAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalAccount.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List the external invoices on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_invoices">list_account_external_invoices api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the the external_invoices on an account.
   */
  public Pager<ExternalInvoice> listAccountExternalInvoices(String accountId) {
    return listAccountExternalInvoices(accountId, new ListAccountExternalInvoicesParams());
  }

  /**
   * List the external invoices on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_invoices">list_account_external_invoices api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountExternalInvoicesParams} for this endpoint.
     * @return A list of the the external_invoices on an account.
   */
  public Pager<ExternalInvoice> listAccountExternalInvoices(String accountId, ListAccountExternalInvoicesParams queryParams) {
    final String url = "/accounts/{account_id}/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountExternalInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalInvoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the external invoices on an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_invoices">list_account_external_invoices api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountExternalInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_invoices on an account.
   */
  public Pager<ExternalInvoice> listAccountExternalInvoices(String accountId, ListAccountExternalInvoicesParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountExternalInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalInvoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_invoices">list_account_invoices api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the account's invoices.
   */
  public Pager<Invoice> listAccountInvoices(String accountId) {
    return listAccountInvoices(accountId, new ListAccountInvoicesParams());
  }

  /**
   * List an account's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_invoices">list_account_invoices api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountInvoicesParams} for this endpoint.
     * @return A list of the account's invoices.
   */
  public Pager<Invoice> listAccountInvoices(String accountId, ListAccountInvoicesParams queryParams) {
    final String url = "/accounts/{account_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_invoices">list_account_invoices api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the account's invoices.
   */
  public Pager<Invoice> listAccountInvoices(String accountId, ListAccountInvoicesParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an invoice for pending line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_invoice">create_invoice api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Returns the new invoices.
   */
  public InvoiceCollection createInvoice(String accountId, InvoiceCreate body) {
    final String url = "/accounts/{account_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an invoice for pending line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_invoice">create_invoice api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new invoices.
   */
  public InvoiceCollection createInvoice(String accountId, InvoiceCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Preview new invoice for pending line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_invoice">preview_invoice api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Returns the invoice previews.
   */
  public InvoiceCollection previewInvoice(String accountId, InvoiceCreate body) {
    final String url = "/accounts/{account_id}/invoices/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Preview new invoice for pending line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_invoice">preview_invoice api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the invoice previews.
   */
  public InvoiceCollection previewInvoice(String accountId, InvoiceCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/invoices/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List an account's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_line_items">list_account_line_items api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the account's line items.
   */
  public Pager<LineItem> listAccountLineItems(String accountId) {
    return listAccountLineItems(accountId, new ListAccountLineItemsParams());
  }

  /**
   * List an account's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_line_items">list_account_line_items api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountLineItemsParams} for this endpoint.
     * @return A list of the account's line items.
   */
  public Pager<LineItem> listAccountLineItems(String accountId, ListAccountLineItemsParams queryParams) {
    final String url = "/accounts/{account_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_line_items">list_account_line_items api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountLineItemsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the account's line items.
   */
  public Pager<LineItem> listAccountLineItems(String accountId, ListAccountLineItemsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new line item for the account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_line_item">create_line_item api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Returns the new line item.
   */
  public LineItem createLineItem(String accountId, LineItemCreate body) {
    final String url = "/accounts/{account_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = LineItem.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new line item for the account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_line_item">create_line_item api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new line item.
   */
  public LineItem createLineItem(String accountId, LineItemCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = LineItem.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List an account's notes
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_notes">list_account_notes api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of an account's notes.
   */
  public Pager<AccountNote> listAccountNotes(String accountId) {
    return listAccountNotes(accountId, new ListAccountNotesParams());
  }

  /**
   * List an account's notes
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_notes">list_account_notes api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountNotesParams} for this endpoint.
     * @return A list of an account's notes.
   */
  public Pager<AccountNote> listAccountNotes(String accountId, ListAccountNotesParams queryParams) {
    final String url = "/accounts/{account_id}/notes";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountNotesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AccountNote.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's notes
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_notes">list_account_notes api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountNotesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of an account's notes.
   */
  public Pager<AccountNote> listAccountNotes(String accountId, ListAccountNotesParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/notes";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountNotesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AccountNote.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an account note
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_account_note">create_account_note api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return An account note.
   */
  public AccountNote createAccountNote(String accountId, AccountNoteCreate body) {
    final String url = "/accounts/{account_id}/notes";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountNote.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an account note
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_account_note">create_account_note api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An account note.
   */
  public AccountNote createAccountNote(String accountId, AccountNoteCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/notes";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountNote.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch an account note
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_note">get_account_note api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param accountNoteId Account Note ID.
     * @return An account note.
   */
  public AccountNote getAccountNote(String accountId, String accountNoteId) {
    final String url = "/accounts/{account_id}/notes/{account_note_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("account_note_id", accountNoteId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountNote.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an account note
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_account_note">get_account_note api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param accountNoteId Account Note ID.
   * @param options The {@link RequestOptions} for this request.
     * @return An account note.
   */
  public AccountNote getAccountNote(String accountId, String accountNoteId, RequestOptions options) {
    final String url = "/accounts/{account_id}/notes/{account_note_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("account_note_id", accountNoteId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AccountNote.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Delete an account note
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_account_note">remove_account_note api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param accountNoteId Account Note ID.
   */
  public void removeAccountNote(String accountId, String accountNoteId) {
    final String url = "/accounts/{account_id}/notes/{account_note_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("account_note_id", accountNoteId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Delete an account note
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_account_note">remove_account_note api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param accountNoteId Account Note ID.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeAccountNote(String accountId, String accountNoteId, RequestOptions options) {
    final String url = "/accounts/{account_id}/notes/{account_note_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("account_note_id", accountNoteId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * Fetch a list of an account's shipping addresses
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_shipping_addresses">list_shipping_addresses api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of an account's shipping addresses.
   */
  public Pager<ShippingAddress> listShippingAddresses(String accountId) {
    return listShippingAddresses(accountId, new ListShippingAddressesParams());
  }

  /**
   * Fetch a list of an account's shipping addresses
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_shipping_addresses">list_shipping_addresses api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListShippingAddressesParams} for this endpoint.
     * @return A list of an account's shipping addresses.
   */
  public Pager<ShippingAddress> listShippingAddresses(String accountId, ListShippingAddressesParams queryParams) {
    final String url = "/accounts/{account_id}/shipping_addresses";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListShippingAddressesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ShippingAddress.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a list of an account's shipping addresses
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_shipping_addresses">list_shipping_addresses api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListShippingAddressesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of an account's shipping addresses.
   */
  public Pager<ShippingAddress> listShippingAddresses(String accountId, ListShippingAddressesParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/shipping_addresses";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListShippingAddressesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ShippingAddress.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new shipping address for the account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_shipping_address">create_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return Returns the new shipping address.
   */
  public ShippingAddress createShippingAddress(String accountId, ShippingAddressCreate body) {
    final String url = "/accounts/{account_id}/shipping_addresses";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingAddress.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new shipping address for the account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_shipping_address">create_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new shipping address.
   */
  public ShippingAddress createShippingAddress(String accountId, ShippingAddressCreate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/shipping_addresses";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingAddress.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch an account's shipping address
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_shipping_address">get_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param shippingAddressId Shipping Address ID.
     * @return A shipping address.
   */
  public ShippingAddress getShippingAddress(String accountId, String shippingAddressId) {
    final String url = "/accounts/{account_id}/shipping_addresses/{shipping_address_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("shipping_address_id", shippingAddressId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingAddress.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an account's shipping address
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_shipping_address">get_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param shippingAddressId Shipping Address ID.
   * @param options The {@link RequestOptions} for this request.
     * @return A shipping address.
   */
  public ShippingAddress getShippingAddress(String accountId, String shippingAddressId, RequestOptions options) {
    final String url = "/accounts/{account_id}/shipping_addresses/{shipping_address_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("shipping_address_id", shippingAddressId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingAddress.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an account's shipping address
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_shipping_address">update_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param shippingAddressId Shipping Address ID.
   * @param body The body of the request.
     * @return The updated shipping address.
   */
  public ShippingAddress updateShippingAddress(String accountId, String shippingAddressId, ShippingAddressUpdate body) {
    final String url = "/accounts/{account_id}/shipping_addresses/{shipping_address_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("shipping_address_id", shippingAddressId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingAddress.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an account's shipping address
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_shipping_address">update_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param shippingAddressId Shipping Address ID.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated shipping address.
   */
  public ShippingAddress updateShippingAddress(String accountId, String shippingAddressId, ShippingAddressUpdate body, RequestOptions options) {
    final String url = "/accounts/{account_id}/shipping_addresses/{shipping_address_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("shipping_address_id", shippingAddressId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingAddress.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove an account's shipping address
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_shipping_address">remove_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param shippingAddressId Shipping Address ID.
   */
  public void removeShippingAddress(String accountId, String shippingAddressId) {
    final String url = "/accounts/{account_id}/shipping_addresses/{shipping_address_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("shipping_address_id", shippingAddressId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Remove an account's shipping address
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_shipping_address">remove_shipping_address api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param shippingAddressId Shipping Address ID.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeShippingAddress(String accountId, String shippingAddressId, RequestOptions options) {
    final String url = "/accounts/{account_id}/shipping_addresses/{shipping_address_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    urlParams.put("shipping_address_id", shippingAddressId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * List an account's subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_subscriptions">list_account_subscriptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the account's subscriptions.
   */
  public Pager<Subscription> listAccountSubscriptions(String accountId) {
    return listAccountSubscriptions(accountId, new ListAccountSubscriptionsParams());
  }

  /**
   * List an account's subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_subscriptions">list_account_subscriptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountSubscriptionsParams} for this endpoint.
     * @return A list of the account's subscriptions.
   */
  public Pager<Subscription> listAccountSubscriptions(String accountId, ListAccountSubscriptionsParams queryParams) {
    final String url = "/accounts/{account_id}/subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Subscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_subscriptions">list_account_subscriptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountSubscriptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the account's subscriptions.
   */
  public Pager<Subscription> listAccountSubscriptions(String accountId, ListAccountSubscriptionsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Subscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's transactions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_transactions">list_account_transactions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the account's transactions.
   */
  public Pager<Transaction> listAccountTransactions(String accountId) {
    return listAccountTransactions(accountId, new ListAccountTransactionsParams());
  }

  /**
   * List an account's transactions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_transactions">list_account_transactions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountTransactionsParams} for this endpoint.
     * @return A list of the account's transactions.
   */
  public Pager<Transaction> listAccountTransactions(String accountId, ListAccountTransactionsParams queryParams) {
    final String url = "/accounts/{account_id}/transactions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountTransactionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Transaction.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's transactions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_transactions">list_account_transactions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountTransactionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the account's transactions.
   */
  public Pager<Transaction> listAccountTransactions(String accountId, ListAccountTransactionsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/transactions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountTransactionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Transaction.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's child accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_child_accounts">list_child_accounts api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of an account's child accounts.
   */
  public Pager<Account> listChildAccounts(String accountId) {
    return listChildAccounts(accountId, new ListChildAccountsParams());
  }

  /**
   * List an account's child accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_child_accounts">list_child_accounts api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListChildAccountsParams} for this endpoint.
     * @return A list of an account's child accounts.
   */
  public Pager<Account> listChildAccounts(String accountId, ListChildAccountsParams queryParams) {
    final String url = "/accounts/{account_id}/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListChildAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Account.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's child accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_child_accounts">list_child_accounts api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListChildAccountsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of an account's child accounts.
   */
  public Pager<Account> listChildAccounts(String accountId, ListChildAccountsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListChildAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Account.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's account acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_acquisition">list_account_acquisition api documentation</a>
     * @return A list of the site's account acquisition data.
   */
  public Pager<AccountAcquisition> listAccountAcquisition() {
    return listAccountAcquisition(new ListAccountAcquisitionParams());
  }

  /**
   * List a site's account acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_acquisition">list_account_acquisition api documentation</a>
   * @param queryParams The {@link ListAccountAcquisitionParams} for this endpoint.
     * @return A list of the site's account acquisition data.
   */
  public Pager<AccountAcquisition> listAccountAcquisition(ListAccountAcquisitionParams queryParams) {
    final String url = "/acquisitions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListAccountAcquisitionParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AccountAcquisition.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's account acquisition data
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_acquisition">list_account_acquisition api documentation</a>
   * @param queryParams The {@link ListAccountAcquisitionParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's account acquisition data.
   */
  public Pager<AccountAcquisition> listAccountAcquisition(ListAccountAcquisitionParams queryParams, RequestOptions options) {
    final String url = "/acquisitions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListAccountAcquisitionParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AccountAcquisition.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's coupons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_coupons">list_coupons api documentation</a>
     * @return A list of the site's coupons.
   */
  public Pager<Coupon> listCoupons() {
    return listCoupons(new ListCouponsParams());
  }

  /**
   * List a site's coupons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_coupons">list_coupons api documentation</a>
   * @param queryParams The {@link ListCouponsParams} for this endpoint.
     * @return A list of the site's coupons.
   */
  public Pager<Coupon> listCoupons(ListCouponsParams queryParams) {
    final String url = "/coupons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListCouponsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Coupon.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's coupons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_coupons">list_coupons api documentation</a>
   * @param queryParams The {@link ListCouponsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's coupons.
   */
  public Pager<Coupon> listCoupons(ListCouponsParams queryParams, RequestOptions options) {
    final String url = "/coupons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListCouponsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Coupon.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_coupon">create_coupon api documentation</a>
   * @param body The body of the request.
     * @return A new coupon.
   */
  public Coupon createCoupon(CouponCreate body) {
    final String url = "/coupons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_coupon">create_coupon api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A new coupon.
   */
  public Coupon createCoupon(CouponCreate body, RequestOptions options) {
    final String url = "/coupons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_coupon">get_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
     * @return A coupon.
   */
  public Coupon getCoupon(String couponId) {
    final String url = "/coupons/{coupon_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_coupon">get_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param options The {@link RequestOptions} for this request.
     * @return A coupon.
   */
  public Coupon getCoupon(String couponId, RequestOptions options) {
    final String url = "/coupons/{coupon_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an active coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_coupon">update_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
     * @return The updated coupon.
   */
  public Coupon updateCoupon(String couponId, CouponUpdate body) {
    final String url = "/coupons/{coupon_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an active coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_coupon">update_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated coupon.
   */
  public Coupon updateCoupon(String couponId, CouponUpdate body, RequestOptions options) {
    final String url = "/coupons/{coupon_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Expire a coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_coupon">deactivate_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
     * @return The expired Coupon
   */
  public Coupon deactivateCoupon(String couponId) {
    final String url = "/coupons/{coupon_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Expire a coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_coupon">deactivate_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param options The {@link RequestOptions} for this request.
     * @return The expired Coupon
   */
  public Coupon deactivateCoupon(String couponId, RequestOptions options) {
    final String url = "/coupons/{coupon_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * Generate unique coupon codes
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/generate_unique_coupon_codes">generate_unique_coupon_codes api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
     * @return A set of parameters that can be passed to the `list_unique_coupon_codes`
endpoint to obtain only the newly generated `UniqueCouponCodes`.

   */
  public UniqueCouponCodeParams generateUniqueCouponCodes(String couponId, CouponBulkCreate body) {
    final String url = "/coupons/{coupon_id}/generate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCodeParams.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Generate unique coupon codes
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/generate_unique_coupon_codes">generate_unique_coupon_codes api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A set of parameters that can be passed to the `list_unique_coupon_codes`
endpoint to obtain only the newly generated `UniqueCouponCodes`.

   */
  public UniqueCouponCodeParams generateUniqueCouponCodes(String couponId, CouponBulkCreate body, RequestOptions options) {
    final String url = "/coupons/{coupon_id}/generate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCodeParams.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Generate unique coupon codes synchronously
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/generate_unique_coupon_codes_sync">generate_unique_coupon_codes_sync api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
     * @return The newly generated unique coupon codes.
   */
  public UniqueCouponCodeGenerationResponse generateUniqueCouponCodesSync(String couponId, CouponBulkCreateSync body) {
    final String url = "/coupons/{coupon_id}/generate_sync";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCodeGenerationResponse.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Generate unique coupon codes synchronously
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/generate_unique_coupon_codes_sync">generate_unique_coupon_codes_sync api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The newly generated unique coupon codes.
   */
  public UniqueCouponCodeGenerationResponse generateUniqueCouponCodesSync(String couponId, CouponBulkCreateSync body, RequestOptions options) {
    final String url = "/coupons/{coupon_id}/generate_sync";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCodeGenerationResponse.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Restore an inactive coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/restore_coupon">restore_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
     * @return The restored coupon.
   */
  public Coupon restoreCoupon(String couponId, CouponUpdate body) {
    final String url = "/coupons/{coupon_id}/restore";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Restore an inactive coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/restore_coupon">restore_coupon api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The restored coupon.
   */
  public Coupon restoreCoupon(String couponId, CouponUpdate body, RequestOptions options) {
    final String url = "/coupons/{coupon_id}/restore";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Coupon.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * List unique coupon codes associated with a bulk coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_unique_coupon_codes">list_unique_coupon_codes api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
     * @return A list of unique coupon codes that were generated
   */
  public Pager<UniqueCouponCode> listUniqueCouponCodes(String couponId) {
    return listUniqueCouponCodes(couponId, new ListUniqueCouponCodesParams());
  }

  /**
   * List unique coupon codes associated with a bulk coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_unique_coupon_codes">list_unique_coupon_codes api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param queryParams The {@link ListUniqueCouponCodesParams} for this endpoint.
     * @return A list of unique coupon codes that were generated
   */
  public Pager<UniqueCouponCode> listUniqueCouponCodes(String couponId, ListUniqueCouponCodesParams queryParams) {
    final String url = "/coupons/{coupon_id}/unique_coupon_codes";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    if (queryParams == null) queryParams = new ListUniqueCouponCodesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, UniqueCouponCode.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List unique coupon codes associated with a bulk coupon
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_unique_coupon_codes">list_unique_coupon_codes api documentation</a>
   * @param couponId Coupon ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-10off`.
   * @param queryParams The {@link ListUniqueCouponCodesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of unique coupon codes that were generated
   */
  public Pager<UniqueCouponCode> listUniqueCouponCodes(String couponId, ListUniqueCouponCodesParams queryParams, RequestOptions options) {
    final String url = "/coupons/{coupon_id}/unique_coupon_codes";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("coupon_id", couponId);
    if (queryParams == null) queryParams = new ListUniqueCouponCodesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, UniqueCouponCode.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's credit payments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_credit_payments">list_credit_payments api documentation</a>
     * @return A list of the site's credit payments.
   */
  public Pager<CreditPayment> listCreditPayments() {
    return listCreditPayments(new ListCreditPaymentsParams());
  }

  /**
   * List a site's credit payments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_credit_payments">list_credit_payments api documentation</a>
   * @param queryParams The {@link ListCreditPaymentsParams} for this endpoint.
     * @return A list of the site's credit payments.
   */
  public Pager<CreditPayment> listCreditPayments(ListCreditPaymentsParams queryParams) {
    final String url = "/credit_payments";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListCreditPaymentsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CreditPayment.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's credit payments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_credit_payments">list_credit_payments api documentation</a>
   * @param queryParams The {@link ListCreditPaymentsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's credit payments.
   */
  public Pager<CreditPayment> listCreditPayments(ListCreditPaymentsParams queryParams, RequestOptions options) {
    final String url = "/credit_payments";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListCreditPaymentsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CreditPayment.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a credit payment
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_credit_payment">get_credit_payment api documentation</a>
   * @param creditPaymentId Credit Payment ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A credit payment.
   */
  public CreditPayment getCreditPayment(String creditPaymentId) {
    final String url = "/credit_payments/{credit_payment_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("credit_payment_id", creditPaymentId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CreditPayment.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a credit payment
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_credit_payment">get_credit_payment api documentation</a>
   * @param creditPaymentId Credit Payment ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A credit payment.
   */
  public CreditPayment getCreditPayment(String creditPaymentId, RequestOptions options) {
    final String url = "/credit_payments/{credit_payment_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("credit_payment_id", creditPaymentId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CreditPayment.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List a site's custom field definitions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_custom_field_definitions">list_custom_field_definitions api documentation</a>
     * @return A list of the site's custom field definitions.
   */
  public Pager<CustomFieldDefinition> listCustomFieldDefinitions() {
    return listCustomFieldDefinitions(new ListCustomFieldDefinitionsParams());
  }

  /**
   * List a site's custom field definitions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_custom_field_definitions">list_custom_field_definitions api documentation</a>
   * @param queryParams The {@link ListCustomFieldDefinitionsParams} for this endpoint.
     * @return A list of the site's custom field definitions.
   */
  public Pager<CustomFieldDefinition> listCustomFieldDefinitions(ListCustomFieldDefinitionsParams queryParams) {
    final String url = "/custom_field_definitions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListCustomFieldDefinitionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CustomFieldDefinition.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's custom field definitions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_custom_field_definitions">list_custom_field_definitions api documentation</a>
   * @param queryParams The {@link ListCustomFieldDefinitionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's custom field definitions.
   */
  public Pager<CustomFieldDefinition> listCustomFieldDefinitions(ListCustomFieldDefinitionsParams queryParams, RequestOptions options) {
    final String url = "/custom_field_definitions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListCustomFieldDefinitionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CustomFieldDefinition.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an custom field definition
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_custom_field_definition">get_custom_field_definition api documentation</a>
   * @param customFieldDefinitionId Custom Field Definition ID
     * @return A custom field definition.
   */
  public CustomFieldDefinition getCustomFieldDefinition(String customFieldDefinitionId) {
    final String url = "/custom_field_definitions/{custom_field_definition_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("custom_field_definition_id", customFieldDefinitionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CustomFieldDefinition.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an custom field definition
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_custom_field_definition">get_custom_field_definition api documentation</a>
   * @param customFieldDefinitionId Custom Field Definition ID
   * @param options The {@link RequestOptions} for this request.
     * @return A custom field definition.
   */
  public CustomFieldDefinition getCustomFieldDefinition(String customFieldDefinitionId, RequestOptions options) {
    final String url = "/custom_field_definitions/{custom_field_definition_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("custom_field_definition_id", customFieldDefinitionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CustomFieldDefinition.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Create a new general ledger account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_general_ledger_account">create_general_ledger_account api documentation</a>
   * @param body The body of the request.
     * @return A new general ledger account.
   */
  public GeneralLedgerAccount createGeneralLedgerAccount(GeneralLedgerAccountCreate body) {
    final String url = "/general_ledger_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GeneralLedgerAccount.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new general ledger account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_general_ledger_account">create_general_ledger_account api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A new general ledger account.
   */
  public GeneralLedgerAccount createGeneralLedgerAccount(GeneralLedgerAccountCreate body, RequestOptions options) {
    final String url = "/general_ledger_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GeneralLedgerAccount.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List a site's general ledger accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_general_ledger_accounts">list_general_ledger_accounts api documentation</a>
     * @return A list of the site's general ledger accounts.
   */
  public Pager<GeneralLedgerAccount> listGeneralLedgerAccounts() {
    return listGeneralLedgerAccounts(new ListGeneralLedgerAccountsParams());
  }

  /**
   * List a site's general ledger accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_general_ledger_accounts">list_general_ledger_accounts api documentation</a>
   * @param queryParams The {@link ListGeneralLedgerAccountsParams} for this endpoint.
     * @return A list of the site's general ledger accounts.
   */
  public Pager<GeneralLedgerAccount> listGeneralLedgerAccounts(ListGeneralLedgerAccountsParams queryParams) {
    final String url = "/general_ledger_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListGeneralLedgerAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, GeneralLedgerAccount.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's general ledger accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_general_ledger_accounts">list_general_ledger_accounts api documentation</a>
   * @param queryParams The {@link ListGeneralLedgerAccountsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's general ledger accounts.
   */
  public Pager<GeneralLedgerAccount> listGeneralLedgerAccounts(ListGeneralLedgerAccountsParams queryParams, RequestOptions options) {
    final String url = "/general_ledger_accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListGeneralLedgerAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, GeneralLedgerAccount.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a general ledger account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_general_ledger_account">get_general_ledger_account api documentation</a>
   * @param generalLedgerAccountId General Ledger Account ID
     * @return A general ledger account.
   */
  public GeneralLedgerAccount getGeneralLedgerAccount(String generalLedgerAccountId) {
    final String url = "/general_ledger_accounts/{general_ledger_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("general_ledger_account_id", generalLedgerAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GeneralLedgerAccount.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a general ledger account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_general_ledger_account">get_general_ledger_account api documentation</a>
   * @param generalLedgerAccountId General Ledger Account ID
   * @param options The {@link RequestOptions} for this request.
     * @return A general ledger account.
   */
  public GeneralLedgerAccount getGeneralLedgerAccount(String generalLedgerAccountId, RequestOptions options) {
    final String url = "/general_ledger_accounts/{general_ledger_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("general_ledger_account_id", generalLedgerAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GeneralLedgerAccount.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update a general ledger account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_general_ledger_account">update_general_ledger_account api documentation</a>
   * @param generalLedgerAccountId General Ledger Account ID
   * @param body The body of the request.
     * @return The updated general ledger account.
   */
  public GeneralLedgerAccount updateGeneralLedgerAccount(String generalLedgerAccountId, GeneralLedgerAccountUpdate body) {
    final String url = "/general_ledger_accounts/{general_ledger_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("general_ledger_account_id", generalLedgerAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GeneralLedgerAccount.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update a general ledger account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_general_ledger_account">update_general_ledger_account api documentation</a>
   * @param generalLedgerAccountId General Ledger Account ID
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated general ledger account.
   */
  public GeneralLedgerAccount updateGeneralLedgerAccount(String generalLedgerAccountId, GeneralLedgerAccountUpdate body, RequestOptions options) {
    final String url = "/general_ledger_accounts/{general_ledger_account_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("general_ledger_account_id", generalLedgerAccountId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GeneralLedgerAccount.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Get a single Performance Obligation.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_performance_obligation">get_performance_obligation api documentation</a>
   * @param performanceObligationId Performance Obligation id.
     * @return A single Performance Obligation.
   */
  public PerformanceObligation getPerformanceObligation(String performanceObligationId) {
    final String url = "/performance_obligations/{performance_obligation_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("performance_obligation_id", performanceObligationId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = PerformanceObligation.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Get a single Performance Obligation.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_performance_obligation">get_performance_obligation api documentation</a>
   * @param performanceObligationId Performance Obligation id.
   * @param options The {@link RequestOptions} for this request.
     * @return A single Performance Obligation.
   */
  public PerformanceObligation getPerformanceObligation(String performanceObligationId, RequestOptions options) {
    final String url = "/performance_obligations/{performance_obligation_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("performance_obligation_id", performanceObligationId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = PerformanceObligation.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Get a site's Performance Obligations
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_performance_obligations">get_performance_obligations api documentation</a>
     * @return A list of Performance Obligations.
   */
  public Pager<PerformanceObligation> getPerformanceObligations() {
    final String url = "/performance_obligations";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, PerformanceObligation.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * Get a site's Performance Obligations
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_performance_obligations">get_performance_obligations api documentation</a>
   * @param options The {@link RequestOptions} for this request.
     * @return A list of Performance Obligations.
   */
  public Pager<PerformanceObligation> getPerformanceObligations(RequestOptions options) {
    final String url = "/performance_obligations";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, PerformanceObligation.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List an invoice template's associated accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_template_accounts">list_invoice_template_accounts api documentation</a>
   * @param invoiceTemplateId Invoice template ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of an invoice template's associated accounts.
   */
  public Pager<Account> listInvoiceTemplateAccounts(String invoiceTemplateId) {
    return listInvoiceTemplateAccounts(invoiceTemplateId, new ListInvoiceTemplateAccountsParams());
  }

  /**
   * List an invoice template's associated accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_template_accounts">list_invoice_template_accounts api documentation</a>
   * @param invoiceTemplateId Invoice template ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListInvoiceTemplateAccountsParams} for this endpoint.
     * @return A list of an invoice template's associated accounts.
   */
  public Pager<Account> listInvoiceTemplateAccounts(String invoiceTemplateId, ListInvoiceTemplateAccountsParams queryParams) {
    final String url = "/invoice_templates/{invoice_template_id}/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_template_id", invoiceTemplateId);
    if (queryParams == null) queryParams = new ListInvoiceTemplateAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Account.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an invoice template's associated accounts
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_template_accounts">list_invoice_template_accounts api documentation</a>
   * @param invoiceTemplateId Invoice template ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListInvoiceTemplateAccountsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of an invoice template's associated accounts.
   */
  public Pager<Account> listInvoiceTemplateAccounts(String invoiceTemplateId, ListInvoiceTemplateAccountsParams queryParams, RequestOptions options) {
    final String url = "/invoice_templates/{invoice_template_id}/accounts";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_template_id", invoiceTemplateId);
    if (queryParams == null) queryParams = new ListInvoiceTemplateAccountsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Account.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_items">list_items api documentation</a>
     * @return A list of the site's items.
   */
  public Pager<Item> listItems() {
    return listItems(new ListItemsParams());
  }

  /**
   * List a site's items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_items">list_items api documentation</a>
   * @param queryParams The {@link ListItemsParams} for this endpoint.
     * @return A list of the site's items.
   */
  public Pager<Item> listItems(ListItemsParams queryParams) {
    final String url = "/items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Item.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_items">list_items api documentation</a>
   * @param queryParams The {@link ListItemsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's items.
   */
  public Pager<Item> listItems(ListItemsParams queryParams, RequestOptions options) {
    final String url = "/items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Item.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_item">create_item api documentation</a>
   * @param body The body of the request.
     * @return A new item.
   */
  public Item createItem(ItemCreate body) {
    final String url = "/items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_item">create_item api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A new item.
   */
  public Item createItem(ItemCreate body, RequestOptions options) {
    final String url = "/items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch an item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_item">get_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
     * @return An item.
   */
  public Item getItem(String itemId) {
    final String url = "/items/{item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_item">get_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
   * @param options The {@link RequestOptions} for this request.
     * @return An item.
   */
  public Item getItem(String itemId, RequestOptions options) {
    final String url = "/items/{item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an active item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_item">update_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
   * @param body The body of the request.
     * @return The updated item.
   */
  public Item updateItem(String itemId, ItemUpdate body) {
    final String url = "/items/{item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an active item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_item">update_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated item.
   */
  public Item updateItem(String itemId, ItemUpdate body, RequestOptions options) {
    final String url = "/items/{item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Deactivate an item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_item">deactivate_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
     * @return An item.
   */
  public Item deactivateItem(String itemId) {
    final String url = "/items/{item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Deactivate an item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_item">deactivate_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
   * @param options The {@link RequestOptions} for this request.
     * @return An item.
   */
  public Item deactivateItem(String itemId, RequestOptions options) {
    final String url = "/items/{item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * Reactivate an inactive item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_item">reactivate_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
     * @return An item.
   */
  public Item reactivateItem(String itemId) {
    final String url = "/items/{item_id}/reactivate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Reactivate an inactive item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_item">reactivate_item api documentation</a>
   * @param itemId Item ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-red`.
   * @param options The {@link RequestOptions} for this request.
     * @return An item.
   */
  public Item reactivateItem(String itemId, RequestOptions options) {
    final String url = "/items/{item_id}/reactivate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("item_id", itemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Item.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * List a site's measured units
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_measured_unit">list_measured_unit api documentation</a>
     * @return A list of the site's measured units.
   */
  public Pager<MeasuredUnit> listMeasuredUnit() {
    return listMeasuredUnit(new ListMeasuredUnitParams());
  }

  /**
   * List a site's measured units
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_measured_unit">list_measured_unit api documentation</a>
   * @param queryParams The {@link ListMeasuredUnitParams} for this endpoint.
     * @return A list of the site's measured units.
   */
  public Pager<MeasuredUnit> listMeasuredUnit(ListMeasuredUnitParams queryParams) {
    final String url = "/measured_units";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListMeasuredUnitParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, MeasuredUnit.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's measured units
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_measured_unit">list_measured_unit api documentation</a>
   * @param queryParams The {@link ListMeasuredUnitParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's measured units.
   */
  public Pager<MeasuredUnit> listMeasuredUnit(ListMeasuredUnitParams queryParams, RequestOptions options) {
    final String url = "/measured_units";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListMeasuredUnitParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, MeasuredUnit.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_measured_unit">create_measured_unit api documentation</a>
   * @param body The body of the request.
     * @return A new measured unit.
   */
  public MeasuredUnit createMeasuredUnit(MeasuredUnitCreate body) {
    final String url = "/measured_units";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_measured_unit">create_measured_unit api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A new measured unit.
   */
  public MeasuredUnit createMeasuredUnit(MeasuredUnitCreate body, RequestOptions options) {
    final String url = "/measured_units";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_measured_unit">get_measured_unit api documentation</a>
   * @param measuredUnitId Measured unit ID or name. For ID no prefix is used e.g. `e28zov4fw0v2`. For name use prefix `name-`, e.g. `name-Storage`.
     * @return An item.
   */
  public MeasuredUnit getMeasuredUnit(String measuredUnitId) {
    final String url = "/measured_units/{measured_unit_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("measured_unit_id", measuredUnitId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_measured_unit">get_measured_unit api documentation</a>
   * @param measuredUnitId Measured unit ID or name. For ID no prefix is used e.g. `e28zov4fw0v2`. For name use prefix `name-`, e.g. `name-Storage`.
   * @param options The {@link RequestOptions} for this request.
     * @return An item.
   */
  public MeasuredUnit getMeasuredUnit(String measuredUnitId, RequestOptions options) {
    final String url = "/measured_units/{measured_unit_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("measured_unit_id", measuredUnitId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update a measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_measured_unit">update_measured_unit api documentation</a>
   * @param measuredUnitId Measured unit ID or name. For ID no prefix is used e.g. `e28zov4fw0v2`. For name use prefix `name-`, e.g. `name-Storage`.
   * @param body The body of the request.
     * @return The updated measured_unit.
   */
  public MeasuredUnit updateMeasuredUnit(String measuredUnitId, MeasuredUnitUpdate body) {
    final String url = "/measured_units/{measured_unit_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("measured_unit_id", measuredUnitId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update a measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_measured_unit">update_measured_unit api documentation</a>
   * @param measuredUnitId Measured unit ID or name. For ID no prefix is used e.g. `e28zov4fw0v2`. For name use prefix `name-`, e.g. `name-Storage`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated measured_unit.
   */
  public MeasuredUnit updateMeasuredUnit(String measuredUnitId, MeasuredUnitUpdate body, RequestOptions options) {
    final String url = "/measured_units/{measured_unit_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("measured_unit_id", measuredUnitId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove a measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_measured_unit">remove_measured_unit api documentation</a>
   * @param measuredUnitId Measured unit ID or name. For ID no prefix is used e.g. `e28zov4fw0v2`. For name use prefix `name-`, e.g. `name-Storage`.
     * @return A measured unit.
   */
  public MeasuredUnit removeMeasuredUnit(String measuredUnitId) {
    final String url = "/measured_units/{measured_unit_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("measured_unit_id", measuredUnitId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Remove a measured unit
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_measured_unit">remove_measured_unit api documentation</a>
   * @param measuredUnitId Measured unit ID or name. For ID no prefix is used e.g. `e28zov4fw0v2`. For name use prefix `name-`, e.g. `name-Storage`.
   * @param options The {@link RequestOptions} for this request.
     * @return A measured unit.
   */
  public MeasuredUnit removeMeasuredUnit(String measuredUnitId, RequestOptions options) {
    final String url = "/measured_units/{measured_unit_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("measured_unit_id", measuredUnitId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = MeasuredUnit.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List a site's external products
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_products">list_external_products api documentation</a>
     * @return A list of the the external_products on a site.
   */
  public Pager<ExternalProduct> listExternalProducts() {
    return listExternalProducts(new ListExternalProductsParams());
  }

  /**
   * List a site's external products
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_products">list_external_products api documentation</a>
   * @param queryParams The {@link ListExternalProductsParams} for this endpoint.
     * @return A list of the the external_products on a site.
   */
  public Pager<ExternalProduct> listExternalProducts(ListExternalProductsParams queryParams) {
    final String url = "/external_products";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListExternalProductsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalProduct.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's external products
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_products">list_external_products api documentation</a>
   * @param queryParams The {@link ListExternalProductsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_products on a site.
   */
  public Pager<ExternalProduct> listExternalProducts(ListExternalProductsParams queryParams, RequestOptions options) {
    final String url = "/external_products";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListExternalProductsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalProduct.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_product">create_external_product api documentation</a>
   * @param body The body of the request.
     * @return Returns the external product
   */
  public ExternalProduct createExternalProduct(ExternalProductCreate body) {
    final String url = "/external_products";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_product">create_external_product api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the external product
   */
  public ExternalProduct createExternalProduct(ExternalProductCreate body, RequestOptions options) {
    final String url = "/external_products";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_product">get_external_product api documentation</a>
   * @param externalProductId External product id
     * @return Settings for an external product.
   */
  public ExternalProduct getExternalProduct(String externalProductId) {
    final String url = "/external_products/{external_product_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_product">get_external_product api documentation</a>
   * @param externalProductId External product id
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for an external product.
   */
  public ExternalProduct getExternalProduct(String externalProductId, RequestOptions options) {
    final String url = "/external_products/{external_product_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_external_product">update_external_product api documentation</a>
   * @param externalProductId External product id
   * @param body The body of the request.
     * @return Settings for an external product.
   */
  public ExternalProduct updateExternalProduct(String externalProductId, ExternalProductUpdate body) {
    final String url = "/external_products/{external_product_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_external_product">update_external_product api documentation</a>
   * @param externalProductId External product id
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for an external product.
   */
  public ExternalProduct updateExternalProduct(String externalProductId, ExternalProductUpdate body, RequestOptions options) {
    final String url = "/external_products/{external_product_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Deactivate an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_external_products">deactivate_external_products api documentation</a>
   * @param externalProductId External product id
     * @return Deactivated external product.
   */
  public ExternalProduct deactivateExternalProducts(String externalProductId) {
    final String url = "/external_products/{external_product_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Deactivate an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_external_products">deactivate_external_products api documentation</a>
   * @param externalProductId External product id
   * @param options The {@link RequestOptions} for this request.
     * @return Deactivated external product.
   */
  public ExternalProduct deactivateExternalProducts(String externalProductId, RequestOptions options) {
    final String url = "/external_products/{external_product_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProduct.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List the external product references for an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_product_external_product_references">list_external_product_external_product_references api documentation</a>
   * @param externalProductId External product id
     * @return A list of the the external product references for an external product.
   */
  public Pager<ExternalProductReferenceCollection> listExternalProductExternalProductReferences(String externalProductId) {
    return listExternalProductExternalProductReferences(externalProductId, new ListExternalProductExternalProductReferencesParams());
  }

  /**
   * List the external product references for an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_product_external_product_references">list_external_product_external_product_references api documentation</a>
   * @param externalProductId External product id
   * @param queryParams The {@link ListExternalProductExternalProductReferencesParams} for this endpoint.
     * @return A list of the the external product references for an external product.
   */
  public Pager<ExternalProductReferenceCollection> listExternalProductExternalProductReferences(String externalProductId, ListExternalProductExternalProductReferencesParams queryParams) {
    final String url = "/external_products/{external_product_id}/external_product_references";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    if (queryParams == null) queryParams = new ListExternalProductExternalProductReferencesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalProductReferenceCollection.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the external product references for an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_product_external_product_references">list_external_product_external_product_references api documentation</a>
   * @param externalProductId External product id
   * @param queryParams The {@link ListExternalProductExternalProductReferencesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external product references for an external product.
   */
  public Pager<ExternalProductReferenceCollection> listExternalProductExternalProductReferences(String externalProductId, ListExternalProductExternalProductReferencesParams queryParams, RequestOptions options) {
    final String url = "/external_products/{external_product_id}/external_product_references";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    if (queryParams == null) queryParams = new ListExternalProductExternalProductReferencesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalProductReferenceCollection.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an external product reference on an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_product_external_product_reference">create_external_product_external_product_reference api documentation</a>
   * @param externalProductId External product id
   * @param body The body of the request.
     * @return Details for the external product reference.
   */
  public ExternalProductReferenceMini createExternalProductExternalProductReference(String externalProductId, ExternalProductReferenceCreate body) {
    final String url = "/external_products/{external_product_id}/external_product_references";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProductReferenceMini.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an external product reference on an external product
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_product_external_product_reference">create_external_product_external_product_reference api documentation</a>
   * @param externalProductId External product id
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Details for the external product reference.
   */
  public ExternalProductReferenceMini createExternalProductExternalProductReference(String externalProductId, ExternalProductReferenceCreate body, RequestOptions options) {
    final String url = "/external_products/{external_product_id}/external_product_references";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProductReferenceMini.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch an external product reference
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_product_external_product_reference">get_external_product_external_product_reference api documentation</a>
   * @param externalProductId External product id
   * @param externalProductReferenceId External product reference ID, e.g. `d39iun2fw1v4`.
     * @return Details for an external product reference.
   */
  public ExternalProductReferenceMini getExternalProductExternalProductReference(String externalProductId, String externalProductReferenceId) {
    final String url = "/external_products/{external_product_id}/external_product_references/{external_product_reference_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    urlParams.put("external_product_reference_id", externalProductReferenceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProductReferenceMini.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an external product reference
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_product_external_product_reference">get_external_product_external_product_reference api documentation</a>
   * @param externalProductId External product id
   * @param externalProductReferenceId External product reference ID, e.g. `d39iun2fw1v4`.
   * @param options The {@link RequestOptions} for this request.
     * @return Details for an external product reference.
   */
  public ExternalProductReferenceMini getExternalProductExternalProductReference(String externalProductId, String externalProductReferenceId, RequestOptions options) {
    final String url = "/external_products/{external_product_id}/external_product_references/{external_product_reference_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    urlParams.put("external_product_reference_id", externalProductReferenceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProductReferenceMini.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Deactivate an external product reference
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_external_product_external_product_reference">deactivate_external_product_external_product_reference api documentation</a>
   * @param externalProductId External product id
   * @param externalProductReferenceId External product reference ID, e.g. `d39iun2fw1v4`.
     * @return Details for an external product reference.
   */
  public ExternalProductReferenceMini deactivateExternalProductExternalProductReference(String externalProductId, String externalProductReferenceId) {
    final String url = "/external_products/{external_product_id}/external_product_references/{external_product_reference_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    urlParams.put("external_product_reference_id", externalProductReferenceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProductReferenceMini.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Deactivate an external product reference
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_external_product_external_product_reference">deactivate_external_product_external_product_reference api documentation</a>
   * @param externalProductId External product id
   * @param externalProductReferenceId External product reference ID, e.g. `d39iun2fw1v4`.
   * @param options The {@link RequestOptions} for this request.
     * @return Details for an external product reference.
   */
  public ExternalProductReferenceMini deactivateExternalProductExternalProductReference(String externalProductId, String externalProductReferenceId, RequestOptions options) {
    final String url = "/external_products/{external_product_id}/external_product_references/{external_product_reference_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_product_id", externalProductId);
    urlParams.put("external_product_reference_id", externalProductReferenceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalProductReferenceMini.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * Create an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_subscription">create_external_subscription api documentation</a>
   * @param body The body of the request.
     * @return Returns the external subscription
   */
  public ExternalSubscription createExternalSubscription(ExternalSubscriptionCreate body) {
    final String url = "/external_subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_subscription">create_external_subscription api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the external subscription
   */
  public ExternalSubscription createExternalSubscription(ExternalSubscriptionCreate body, RequestOptions options) {
    final String url = "/external_subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List the external subscriptions on a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscriptions">list_external_subscriptions api documentation</a>
     * @return A list of the the external_subscriptions on a site.
   */
  public Pager<ExternalSubscription> listExternalSubscriptions() {
    return listExternalSubscriptions(new ListExternalSubscriptionsParams());
  }

  /**
   * List the external subscriptions on a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscriptions">list_external_subscriptions api documentation</a>
   * @param queryParams The {@link ListExternalSubscriptionsParams} for this endpoint.
     * @return A list of the the external_subscriptions on a site.
   */
  public Pager<ExternalSubscription> listExternalSubscriptions(ListExternalSubscriptionsParams queryParams) {
    final String url = "/external_subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListExternalSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalSubscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the external subscriptions on a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscriptions">list_external_subscriptions api documentation</a>
   * @param queryParams The {@link ListExternalSubscriptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_subscriptions on a site.
   */
  public Pager<ExternalSubscription> listExternalSubscriptions(ListExternalSubscriptionsParams queryParams, RequestOptions options) {
    final String url = "/external_subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListExternalSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalSubscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_subscription">get_external_subscription api documentation</a>
   * @param externalSubscriptionId External subscription ID, external_id or uuid. For ID no prefix is used e.g. `e28zov4fw0v2`. For external_id use prefix `external-id-`, e.g. `external-id-123456` and for uuid use prefix `uuid-` e.g. `uuid-7293239bae62777d8c1ae044a9843633`.
     * @return Settings for an external subscription.
   */
  public ExternalSubscription getExternalSubscription(String externalSubscriptionId) {
    final String url = "/external_subscriptions/{external_subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_subscription">get_external_subscription api documentation</a>
   * @param externalSubscriptionId External subscription ID, external_id or uuid. For ID no prefix is used e.g. `e28zov4fw0v2`. For external_id use prefix `external-id-`, e.g. `external-id-123456` and for uuid use prefix `uuid-` e.g. `uuid-7293239bae62777d8c1ae044a9843633`.
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for an external subscription.
   */
  public ExternalSubscription getExternalSubscription(String externalSubscriptionId, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/put_external_subscription">put_external_subscription api documentation</a>
   * @param externalSubscriptionId External subscription id
     * @return Settings for an external subscription.
   */
  public ExternalSubscription putExternalSubscription(String externalSubscriptionId) {
    final String url = "/external_subscriptions/{external_subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Update an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/put_external_subscription">put_external_subscription api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for an external subscription.
   */
  public ExternalSubscription putExternalSubscription(String externalSubscriptionId, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Update an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/put_external_subscription">put_external_subscription api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param body The body of the request.
     * @return Settings for an external subscription.
   */
  public ExternalSubscription putExternalSubscription(String externalSubscriptionId, ExternalSubscriptionUpdate body) {
    final String url = "/external_subscriptions/{external_subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/put_external_subscription">put_external_subscription api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for an external subscription.
   */
  public ExternalSubscription putExternalSubscription(String externalSubscriptionId, ExternalSubscriptionUpdate body, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalSubscription.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * List the external invoices on an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscription_external_invoices">list_external_subscription_external_invoices api documentation</a>
   * @param externalSubscriptionId External subscription id
     * @return A list of the the external_invoices on a site.
   */
  public Pager<ExternalInvoice> listExternalSubscriptionExternalInvoices(String externalSubscriptionId) {
    return listExternalSubscriptionExternalInvoices(externalSubscriptionId, new ListExternalSubscriptionExternalInvoicesParams());
  }

  /**
   * List the external invoices on an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscription_external_invoices">list_external_subscription_external_invoices api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param queryParams The {@link ListExternalSubscriptionExternalInvoicesParams} for this endpoint.
     * @return A list of the the external_invoices on a site.
   */
  public Pager<ExternalInvoice> listExternalSubscriptionExternalInvoices(String externalSubscriptionId, ListExternalSubscriptionExternalInvoicesParams queryParams) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    if (queryParams == null) queryParams = new ListExternalSubscriptionExternalInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalInvoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the external invoices on an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscription_external_invoices">list_external_subscription_external_invoices api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param queryParams The {@link ListExternalSubscriptionExternalInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_invoices on a site.
   */
  public Pager<ExternalInvoice> listExternalSubscriptionExternalInvoices(String externalSubscriptionId, ListExternalSubscriptionExternalInvoicesParams queryParams, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    if (queryParams == null) queryParams = new ListExternalSubscriptionExternalInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalInvoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an external invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_invoice">create_external_invoice api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param body The body of the request.
     * @return Returns the external invoice
   */
  public ExternalInvoice createExternalInvoice(String externalSubscriptionId, ExternalInvoiceCreate body) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalInvoice.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an external invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_external_invoice">create_external_invoice api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the external invoice
   */
  public ExternalInvoice createExternalInvoice(String externalSubscriptionId, ExternalInvoiceCreate body, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalInvoice.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List a site's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoices">list_invoices api documentation</a>
     * @return A list of the site's invoices.
   */
  public Pager<Invoice> listInvoices() {
    return listInvoices(new ListInvoicesParams());
  }

  /**
   * List a site's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoices">list_invoices api documentation</a>
   * @param queryParams The {@link ListInvoicesParams} for this endpoint.
     * @return A list of the site's invoices.
   */
  public Pager<Invoice> listInvoices(ListInvoicesParams queryParams) {
    final String url = "/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoices">list_invoices api documentation</a>
   * @param queryParams The {@link ListInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's invoices.
   */
  public Pager<Invoice> listInvoices(ListInvoicesParams queryParams, RequestOptions options) {
    final String url = "/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_invoice">get_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return An invoice.
   */
  public Invoice getInvoice(String invoiceId) {
    final String url = "/invoices/{invoice_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_invoice">get_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return An invoice.
   */
  public Invoice getInvoice(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_invoice">update_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
     * @return An invoice.
   */
  public Invoice updateInvoice(String invoiceId, InvoiceUpdate body) {
    final String url = "/invoices/{invoice_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_invoice">update_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An invoice.
   */
  public Invoice updateInvoice(String invoiceId, InvoiceUpdate body, RequestOptions options) {
    final String url = "/invoices/{invoice_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Fetch an invoice as a PDF
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_invoice_pdf">get_invoice_pdf api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return An invoice as a PDF.
   */
  public BinaryFile getInvoicePdf(String invoiceId) {
    final String url = "/invoices/{invoice_id}.pdf";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BinaryFile.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an invoice as a PDF
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_invoice_pdf">get_invoice_pdf api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return An invoice as a PDF.
   */
  public BinaryFile getInvoicePdf(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}.pdf";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BinaryFile.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Apply available credit to a pending or past due charge invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/apply_credit_balance">apply_credit_balance api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return The updated invoice.
   */
  public Invoice applyCreditBalance(String invoiceId) {
    final String url = "/invoices/{invoice_id}/apply_credit_balance";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Apply available credit to a pending or past due charge invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/apply_credit_balance">apply_credit_balance api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice applyCreditBalance(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/apply_credit_balance";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Collect a pending or past due, automatic invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/collect_invoice">collect_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return The updated invoice.
   */
  public Invoice collectInvoice(String invoiceId) {
    final String url = "/invoices/{invoice_id}/collect";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Collect a pending or past due, automatic invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/collect_invoice">collect_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice collectInvoice(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/collect";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Collect a pending or past due, automatic invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/collect_invoice">collect_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
     * @return The updated invoice.
   */
  public Invoice collectInvoice(String invoiceId, InvoiceCollect body) {
    final String url = "/invoices/{invoice_id}/collect";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Collect a pending or past due, automatic invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/collect_invoice">collect_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice collectInvoice(String invoiceId, InvoiceCollect body, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/collect";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Mark an open invoice as failed
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/mark_invoice_failed">mark_invoice_failed api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return The updated invoice.
   */
  public Invoice markInvoiceFailed(String invoiceId) {
    final String url = "/invoices/{invoice_id}/mark_failed";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Mark an open invoice as failed
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/mark_invoice_failed">mark_invoice_failed api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice markInvoiceFailed(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/mark_failed";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Mark an open invoice as successful
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/mark_invoice_successful">mark_invoice_successful api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return The updated invoice.
   */
  public Invoice markInvoiceSuccessful(String invoiceId) {
    final String url = "/invoices/{invoice_id}/mark_successful";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Mark an open invoice as successful
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/mark_invoice_successful">mark_invoice_successful api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice markInvoiceSuccessful(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/mark_successful";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Reopen a closed, manual invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reopen_invoice">reopen_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return The updated invoice.
   */
  public Invoice reopenInvoice(String invoiceId) {
    final String url = "/invoices/{invoice_id}/reopen";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Reopen a closed, manual invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reopen_invoice">reopen_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice reopenInvoice(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/reopen";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Void a credit invoice.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/void_invoice">void_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return The updated invoice.
   */
  public Invoice voidInvoice(String invoiceId) {
    final String url = "/invoices/{invoice_id}/void";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Void a credit invoice.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/void_invoice">void_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return The updated invoice.
   */
  public Invoice voidInvoice(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/void";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Record an external payment for a manual invoices.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/record_external_transaction">record_external_transaction api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
     * @return The recorded transaction.
   */
  public Transaction recordExternalTransaction(String invoiceId, ExternalTransaction body) {
    final String url = "/invoices/{invoice_id}/transactions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Record an external payment for a manual invoices.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/record_external_transaction">record_external_transaction api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The recorded transaction.
   */
  public Transaction recordExternalTransaction(String invoiceId, ExternalTransaction body, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/transactions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List an invoice's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_line_items">list_invoice_line_items api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return A list of the invoice's line items.
   */
  public Pager<LineItem> listInvoiceLineItems(String invoiceId) {
    return listInvoiceLineItems(invoiceId, new ListInvoiceLineItemsParams());
  }

  /**
   * List an invoice's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_line_items">list_invoice_line_items api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param queryParams The {@link ListInvoiceLineItemsParams} for this endpoint.
     * @return A list of the invoice's line items.
   */
  public Pager<LineItem> listInvoiceLineItems(String invoiceId, ListInvoiceLineItemsParams queryParams) {
    final String url = "/invoices/{invoice_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    if (queryParams == null) queryParams = new ListInvoiceLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an invoice's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_line_items">list_invoice_line_items api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param queryParams The {@link ListInvoiceLineItemsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the invoice's line items.
   */
  public Pager<LineItem> listInvoiceLineItems(String invoiceId, ListInvoiceLineItemsParams queryParams, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    if (queryParams == null) queryParams = new ListInvoiceLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the coupon redemptions applied to an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_coupon_redemptions">list_invoice_coupon_redemptions api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return A list of the the coupon redemptions associated with the invoice.
   */
  public Pager<CouponRedemption> listInvoiceCouponRedemptions(String invoiceId) {
    return listInvoiceCouponRedemptions(invoiceId, new ListInvoiceCouponRedemptionsParams());
  }

  /**
   * List the coupon redemptions applied to an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_coupon_redemptions">list_invoice_coupon_redemptions api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param queryParams The {@link ListInvoiceCouponRedemptionsParams} for this endpoint.
     * @return A list of the the coupon redemptions associated with the invoice.
   */
  public Pager<CouponRedemption> listInvoiceCouponRedemptions(String invoiceId, ListInvoiceCouponRedemptionsParams queryParams) {
    final String url = "/invoices/{invoice_id}/coupon_redemptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    if (queryParams == null) queryParams = new ListInvoiceCouponRedemptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the coupon redemptions applied to an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_coupon_redemptions">list_invoice_coupon_redemptions api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param queryParams The {@link ListInvoiceCouponRedemptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the coupon redemptions associated with the invoice.
   */
  public Pager<CouponRedemption> listInvoiceCouponRedemptions(String invoiceId, ListInvoiceCouponRedemptionsParams queryParams, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/coupon_redemptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    if (queryParams == null) queryParams = new ListInvoiceCouponRedemptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an invoice's related credit or charge invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_related_invoices">list_related_invoices api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
     * @return A list of the credit or charge invoices associated with the invoice.
   */
  public Pager<Invoice> listRelatedInvoices(String invoiceId) {
    final String url = "/invoices/{invoice_id}/related_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List an invoice's related credit or charge invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_related_invoices">list_related_invoices api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the credit or charge invoices associated with the invoice.
   */
  public Pager<Invoice> listRelatedInvoices(String invoiceId, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/related_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * Refund an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/refund_invoice">refund_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
     * @return Returns the new credit invoice.
   */
  public Invoice refundInvoice(String invoiceId, InvoiceRefund body) {
    final String url = "/invoices/{invoice_id}/refund";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Refund an invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/refund_invoice">refund_invoice api documentation</a>
   * @param invoiceId Invoice ID or number. For ID no prefix is used e.g. `e28zov4fw0v2`. For number use prefix `number-`, e.g. `number-1000`. For number with prefix or country code, use `number-` and `prefix`, e.g. `number-TEST-FR1001`
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new credit invoice.
   */
  public Invoice refundInvoice(String invoiceId, InvoiceRefund body, RequestOptions options) {
    final String url = "/invoices/{invoice_id}/refund";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_id", invoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Invoice.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Create an invoice for revenue recovery
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_invoice_retry">create_invoice_retry api documentation</a>
   * @param body The body of the request.
     * @return Returns the new invoices.
   */
  public InvoiceCollection createInvoiceRetry(RecoveryInvoiceCreate body) {
    final String url = "/invoices/recovery";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an invoice for revenue recovery
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_invoice_retry">create_invoice_retry api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new invoices.
   */
  public InvoiceCollection createInvoiceRetry(RecoveryInvoiceCreate body, RequestOptions options) {
    final String url = "/invoices/recovery";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List a site's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_line_items">list_line_items api documentation</a>
     * @return A list of the site's line items.
   */
  public Pager<LineItem> listLineItems() {
    return listLineItems(new ListLineItemsParams());
  }

  /**
   * List a site's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_line_items">list_line_items api documentation</a>
   * @param queryParams The {@link ListLineItemsParams} for this endpoint.
     * @return A list of the site's line items.
   */
  public Pager<LineItem> listLineItems(ListLineItemsParams queryParams) {
    final String url = "/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_line_items">list_line_items api documentation</a>
   * @param queryParams The {@link ListLineItemsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's line items.
   */
  public Pager<LineItem> listLineItems(ListLineItemsParams queryParams, RequestOptions options) {
    final String url = "/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a line item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_line_item">get_line_item api documentation</a>
   * @param lineItemId Line Item ID.
     * @return A line item.
   */
  public LineItem getLineItem(String lineItemId) {
    final String url = "/line_items/{line_item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("line_item_id", lineItemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = LineItem.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a line item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_line_item">get_line_item api documentation</a>
   * @param lineItemId Line Item ID.
   * @param options The {@link RequestOptions} for this request.
     * @return A line item.
   */
  public LineItem getLineItem(String lineItemId, RequestOptions options) {
    final String url = "/line_items/{line_item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("line_item_id", lineItemId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = LineItem.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Delete an uninvoiced line item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_line_item">remove_line_item api documentation</a>
   * @param lineItemId Line Item ID.
   */
  public void removeLineItem(String lineItemId) {
    final String url = "/line_items/{line_item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("line_item_id", lineItemId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Delete an uninvoiced line item
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_line_item">remove_line_item api documentation</a>
   * @param lineItemId Line Item ID.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeLineItem(String lineItemId, RequestOptions options) {
    final String url = "/line_items/{line_item_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("line_item_id", lineItemId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * List a site's plans
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_plans">list_plans api documentation</a>
     * @return A list of plans.
   */
  public Pager<Plan> listPlans() {
    return listPlans(new ListPlansParams());
  }

  /**
   * List a site's plans
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_plans">list_plans api documentation</a>
   * @param queryParams The {@link ListPlansParams} for this endpoint.
     * @return A list of plans.
   */
  public Pager<Plan> listPlans(ListPlansParams queryParams) {
    final String url = "/plans";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListPlansParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Plan.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's plans
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_plans">list_plans api documentation</a>
   * @param queryParams The {@link ListPlansParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of plans.
   */
  public Pager<Plan> listPlans(ListPlansParams queryParams, RequestOptions options) {
    final String url = "/plans";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListPlansParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Plan.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_plan">create_plan api documentation</a>
   * @param body The body of the request.
     * @return A plan.
   */
  public Plan createPlan(PlanCreate body) {
    final String url = "/plans";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_plan">create_plan api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A plan.
   */
  public Plan createPlan(PlanCreate body, RequestOptions options) {
    final String url = "/plans";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_plan">get_plan api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return A plan.
   */
  public Plan getPlan(String planId) {
    final String url = "/plans/{plan_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_plan">get_plan api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param options The {@link RequestOptions} for this request.
     * @return A plan.
   */
  public Plan getPlan(String planId, RequestOptions options) {
    final String url = "/plans/{plan_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_plan">update_plan api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
     * @return A plan.
   */
  public Plan updatePlan(String planId, PlanUpdate body) {
    final String url = "/plans/{plan_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_plan">update_plan api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A plan.
   */
  public Plan updatePlan(String planId, PlanUpdate body, RequestOptions options) {
    final String url = "/plans/{plan_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_plan">remove_plan api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return Plan deleted
   */
  public Plan removePlan(String planId) {
    final String url = "/plans/{plan_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Remove a plan
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_plan">remove_plan api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param options The {@link RequestOptions} for this request.
     * @return Plan deleted
   */
  public Plan removePlan(String planId, RequestOptions options) {
    final String url = "/plans/{plan_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Plan.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List a plan's add-ons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_plan_add_ons">list_plan_add_ons api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return A list of add-ons.
   */
  public Pager<AddOn> listPlanAddOns(String planId) {
    return listPlanAddOns(planId, new ListPlanAddOnsParams());
  }

  /**
   * List a plan's add-ons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_plan_add_ons">list_plan_add_ons api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param queryParams The {@link ListPlanAddOnsParams} for this endpoint.
     * @return A list of add-ons.
   */
  public Pager<AddOn> listPlanAddOns(String planId, ListPlanAddOnsParams queryParams) {
    final String url = "/plans/{plan_id}/add_ons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    if (queryParams == null) queryParams = new ListPlanAddOnsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AddOn.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a plan's add-ons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_plan_add_ons">list_plan_add_ons api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param queryParams The {@link ListPlanAddOnsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of add-ons.
   */
  public Pager<AddOn> listPlanAddOns(String planId, ListPlanAddOnsParams queryParams, RequestOptions options) {
    final String url = "/plans/{plan_id}/add_ons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    if (queryParams == null) queryParams = new ListPlanAddOnsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AddOn.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_plan_add_on">create_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
     * @return An add-on.
   */
  public AddOn createPlanAddOn(String planId, AddOnCreate body) {
    final String url = "/plans/{plan_id}/add_ons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_plan_add_on">create_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An add-on.
   */
  public AddOn createPlanAddOn(String planId, AddOnCreate body, RequestOptions options) {
    final String url = "/plans/{plan_id}/add_ons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a plan's add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_plan_add_on">get_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return An add-on.
   */
  public AddOn getPlanAddOn(String planId, String addOnId) {
    final String url = "/plans/{plan_id}/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a plan's add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_plan_add_on">get_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param options The {@link RequestOptions} for this request.
     * @return An add-on.
   */
  public AddOn getPlanAddOn(String planId, String addOnId, RequestOptions options) {
    final String url = "/plans/{plan_id}/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_plan_add_on">update_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
     * @return An add-on.
   */
  public AddOn updatePlanAddOn(String planId, String addOnId, AddOnUpdate body) {
    final String url = "/plans/{plan_id}/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_plan_add_on">update_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return An add-on.
   */
  public AddOn updatePlanAddOn(String planId, String addOnId, AddOnUpdate body, RequestOptions options) {
    final String url = "/plans/{plan_id}/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Remove an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_plan_add_on">remove_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return Add-on deleted
   */
  public AddOn removePlanAddOn(String planId, String addOnId) {
    final String url = "/plans/{plan_id}/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Remove an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_plan_add_on">remove_plan_add_on api documentation</a>
   * @param planId Plan ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param options The {@link RequestOptions} for this request.
     * @return Add-on deleted
   */
  public AddOn removePlanAddOn(String planId, String addOnId, RequestOptions options) {
    final String url = "/plans/{plan_id}/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("plan_id", planId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List a site's price segments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_price_segments">list_price_segments api documentation</a>
     * @return A list of price segments.
   */
  public Pager<PriceSegment> listPriceSegments() {
    return listPriceSegments(new ListPriceSegmentsParams());
  }

  /**
   * List a site's price segments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_price_segments">list_price_segments api documentation</a>
   * @param queryParams The {@link ListPriceSegmentsParams} for this endpoint.
     * @return A list of price segments.
   */
  public Pager<PriceSegment> listPriceSegments(ListPriceSegmentsParams queryParams) {
    final String url = "/price_segments";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListPriceSegmentsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, PriceSegment.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's price segments
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_price_segments">list_price_segments api documentation</a>
   * @param queryParams The {@link ListPriceSegmentsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of price segments.
   */
  public Pager<PriceSegment> listPriceSegments(ListPriceSegmentsParams queryParams, RequestOptions options) {
    final String url = "/price_segments";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListPriceSegmentsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, PriceSegment.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a price segment
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_price_segment">get_price_segment api documentation</a>
   * @param priceSegmentId The price segment ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return A price segment.
   */
  public PriceSegment getPriceSegment(String priceSegmentId) {
    final String url = "/price_segments/{price_segment_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("price_segment_id", priceSegmentId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = PriceSegment.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a price segment
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_price_segment">get_price_segment api documentation</a>
   * @param priceSegmentId The price segment ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param options The {@link RequestOptions} for this request.
     * @return A price segment.
   */
  public PriceSegment getPriceSegment(String priceSegmentId, RequestOptions options) {
    final String url = "/price_segments/{price_segment_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("price_segment_id", priceSegmentId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = PriceSegment.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List a site's add-ons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_add_ons">list_add_ons api documentation</a>
     * @return A list of add-ons.
   */
  public Pager<AddOn> listAddOns() {
    return listAddOns(new ListAddOnsParams());
  }

  /**
   * List a site's add-ons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_add_ons">list_add_ons api documentation</a>
   * @param queryParams The {@link ListAddOnsParams} for this endpoint.
     * @return A list of add-ons.
   */
  public Pager<AddOn> listAddOns(ListAddOnsParams queryParams) {
    final String url = "/add_ons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListAddOnsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AddOn.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's add-ons
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_add_ons">list_add_ons api documentation</a>
   * @param queryParams The {@link ListAddOnsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of add-ons.
   */
  public Pager<AddOn> listAddOns(ListAddOnsParams queryParams, RequestOptions options) {
    final String url = "/add_ons";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListAddOnsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, AddOn.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_add_on">get_add_on api documentation</a>
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return An add-on.
   */
  public AddOn getAddOn(String addOnId) {
    final String url = "/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_add_on">get_add_on api documentation</a>
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param options The {@link RequestOptions} for this request.
     * @return An add-on.
   */
  public AddOn getAddOn(String addOnId, RequestOptions options) {
    final String url = "/add_ons/{add_on_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = AddOn.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List a site's shipping methods
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_shipping_methods">list_shipping_methods api documentation</a>
     * @return A list of the site's shipping methods.
   */
  public Pager<ShippingMethod> listShippingMethods() {
    return listShippingMethods(new ListShippingMethodsParams());
  }

  /**
   * List a site's shipping methods
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_shipping_methods">list_shipping_methods api documentation</a>
   * @param queryParams The {@link ListShippingMethodsParams} for this endpoint.
     * @return A list of the site's shipping methods.
   */
  public Pager<ShippingMethod> listShippingMethods(ListShippingMethodsParams queryParams) {
    final String url = "/shipping_methods";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListShippingMethodsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ShippingMethod.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's shipping methods
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_shipping_methods">list_shipping_methods api documentation</a>
   * @param queryParams The {@link ListShippingMethodsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's shipping methods.
   */
  public Pager<ShippingMethod> listShippingMethods(ListShippingMethodsParams queryParams, RequestOptions options) {
    final String url = "/shipping_methods";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListShippingMethodsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ShippingMethod.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new shipping method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_shipping_method">create_shipping_method api documentation</a>
   * @param body The body of the request.
     * @return A new shipping method.
   */
  public ShippingMethod createShippingMethod(ShippingMethodCreate body) {
    final String url = "/shipping_methods";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new shipping method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_shipping_method">create_shipping_method api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A new shipping method.
   */
  public ShippingMethod createShippingMethod(ShippingMethodCreate body, RequestOptions options) {
    final String url = "/shipping_methods";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a shipping method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_shipping_method">get_shipping_method api documentation</a>
   * @param shippingMethodId Shipping Method ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-usps_2-day`.
     * @return A shipping method.
   */
  public ShippingMethod getShippingMethod(String shippingMethodId) {
    final String url = "/shipping_methods/{shipping_method_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("shipping_method_id", shippingMethodId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a shipping method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_shipping_method">get_shipping_method api documentation</a>
   * @param shippingMethodId Shipping Method ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-usps_2-day`.
   * @param options The {@link RequestOptions} for this request.
     * @return A shipping method.
   */
  public ShippingMethod getShippingMethod(String shippingMethodId, RequestOptions options) {
    final String url = "/shipping_methods/{shipping_method_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("shipping_method_id", shippingMethodId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update an active Shipping Method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_shipping_method">update_shipping_method api documentation</a>
   * @param shippingMethodId Shipping Method ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-usps_2-day`.
   * @param body The body of the request.
     * @return The updated shipping method.
   */
  public ShippingMethod updateShippingMethod(String shippingMethodId, ShippingMethodUpdate body) {
    final String url = "/shipping_methods/{shipping_method_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("shipping_method_id", shippingMethodId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update an active Shipping Method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_shipping_method">update_shipping_method api documentation</a>
   * @param shippingMethodId Shipping Method ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-usps_2-day`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated shipping method.
   */
  public ShippingMethod updateShippingMethod(String shippingMethodId, ShippingMethodUpdate body, RequestOptions options) {
    final String url = "/shipping_methods/{shipping_method_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("shipping_method_id", shippingMethodId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Deactivate a shipping method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_shipping_method">deactivate_shipping_method api documentation</a>
   * @param shippingMethodId Shipping Method ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-usps_2-day`.
     * @return A shipping method.
   */
  public ShippingMethod deactivateShippingMethod(String shippingMethodId) {
    final String url = "/shipping_methods/{shipping_method_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("shipping_method_id", shippingMethodId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Deactivate a shipping method
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_shipping_method">deactivate_shipping_method api documentation</a>
   * @param shippingMethodId Shipping Method ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-usps_2-day`.
   * @param options The {@link RequestOptions} for this request.
     * @return A shipping method.
   */
  public ShippingMethod deactivateShippingMethod(String shippingMethodId, RequestOptions options) {
    final String url = "/shipping_methods/{shipping_method_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("shipping_method_id", shippingMethodId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ShippingMethod.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List a site's subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscriptions">list_subscriptions api documentation</a>
     * @return A list of the site's subscriptions.
   */
  public Pager<Subscription> listSubscriptions() {
    return listSubscriptions(new ListSubscriptionsParams());
  }

  /**
   * List a site's subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscriptions">list_subscriptions api documentation</a>
   * @param queryParams The {@link ListSubscriptionsParams} for this endpoint.
     * @return A list of the site's subscriptions.
   */
  public Pager<Subscription> listSubscriptions(ListSubscriptionsParams queryParams) {
    final String url = "/subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Subscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscriptions">list_subscriptions api documentation</a>
   * @param queryParams The {@link ListSubscriptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's subscriptions.
   */
  public Pager<Subscription> listSubscriptions(ListSubscriptionsParams queryParams, RequestOptions options) {
    final String url = "/subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Subscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_subscription">create_subscription api documentation</a>
   * @param body The body of the request.
     * @return A subscription.
   */
  public Subscription createSubscription(SubscriptionCreate body) {
    final String url = "/subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_subscription">create_subscription api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription.
   */
  public Subscription createSubscription(SubscriptionCreate body, RequestOptions options) {
    final String url = "/subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_subscription">get_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A subscription.
   */
  public Subscription getSubscription(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_subscription">get_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription.
   */
  public Subscription getSubscription(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_subscription">update_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
     * @return A subscription.
   */
  public Subscription updateSubscription(String subscriptionId, SubscriptionUpdate body) {
    final String url = "/subscriptions/{subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_subscription">update_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription.
   */
  public Subscription updateSubscription(String subscriptionId, SubscriptionUpdate body, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Terminate a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/terminate_subscription">terminate_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return An expired subscription.
   */
  public Subscription terminateSubscription(String subscriptionId) {
    return terminateSubscription(subscriptionId, new TerminateSubscriptionParams());
  }

  /**
   * Terminate a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/terminate_subscription">terminate_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link TerminateSubscriptionParams} for this endpoint.
     * @return An expired subscription.
   */
  public Subscription terminateSubscription(String subscriptionId, TerminateSubscriptionParams queryParams) {
    final String url = "/subscriptions/{subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new TerminateSubscriptionParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("DELETE", path, paramsMap, returnType);
  }

  /**
   * Terminate a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/terminate_subscription">terminate_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link TerminateSubscriptionParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return An expired subscription.
   */
  public Subscription terminateSubscription(String subscriptionId, TerminateSubscriptionParams queryParams, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new TerminateSubscriptionParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("DELETE", path, paramsMap, options, returnType);
  }

  /**
   * Cancel a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/cancel_subscription">cancel_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A canceled or failed subscription.
   */
  public Subscription cancelSubscription(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/cancel";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Cancel a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/cancel_subscription">cancel_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A canceled or failed subscription.
   */
  public Subscription cancelSubscription(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/cancel";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Cancel a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/cancel_subscription">cancel_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
     * @return A canceled or failed subscription.
   */
  public Subscription cancelSubscription(String subscriptionId, SubscriptionCancel body) {
    final String url = "/subscriptions/{subscription_id}/cancel";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Cancel a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/cancel_subscription">cancel_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A canceled or failed subscription.
   */
  public Subscription cancelSubscription(String subscriptionId, SubscriptionCancel body, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/cancel";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Reactivate a canceled subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_subscription">reactivate_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return An active subscription.
   */
  public Subscription reactivateSubscription(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/reactivate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Reactivate a canceled subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_subscription">reactivate_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return An active subscription.
   */
  public Subscription reactivateSubscription(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/reactivate";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Pause subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/pause_subscription">pause_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
     * @return A subscription.
   */
  public Subscription pauseSubscription(String subscriptionId, SubscriptionPause body) {
    final String url = "/subscriptions/{subscription_id}/pause";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Pause subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/pause_subscription">pause_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription.
   */
  public Subscription pauseSubscription(String subscriptionId, SubscriptionPause body, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/pause";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Resume subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/resume_subscription">resume_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A subscription.
   */
  public Subscription resumeSubscription(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/resume";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Resume subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/resume_subscription">resume_subscription api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription.
   */
  public Subscription resumeSubscription(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/resume";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Convert trial subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/convert_trial">convert_trial api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A subscription.
   */
  public Subscription convertTrial(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/convert_trial";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Convert trial subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/convert_trial">convert_trial api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription.
   */
  public Subscription convertTrial(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/convert_trial";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Subscription.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Fetch a preview of a subscription's renewal invoice(s)
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_preview_renewal">get_preview_renewal api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A preview of the subscription's renewal invoice(s).
   */
  public InvoiceCollection getPreviewRenewal(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/preview_renewal";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a preview of a subscription's renewal invoice(s)
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_preview_renewal">get_preview_renewal api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A preview of the subscription's renewal invoice(s).
   */
  public InvoiceCollection getPreviewRenewal(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/preview_renewal";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Fetch a subscription's pending change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_subscription_change">get_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A subscription's pending change.
   */
  public SubscriptionChange getSubscriptionChange(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/change";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = SubscriptionChange.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a subscription's pending change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_subscription_change">get_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription's pending change.
   */
  public SubscriptionChange getSubscriptionChange(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/change";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = SubscriptionChange.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Create a new subscription change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_subscription_change">create_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
     * @return A subscription change.
   */
  public SubscriptionChange createSubscriptionChange(String subscriptionId, SubscriptionChangeCreate body) {
    final String url = "/subscriptions/{subscription_id}/change";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = SubscriptionChange.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new subscription change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_subscription_change">create_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription change.
   */
  public SubscriptionChange createSubscriptionChange(String subscriptionId, SubscriptionChangeCreate body, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/change";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = SubscriptionChange.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Delete the pending subscription change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_subscription_change">remove_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   */
  public void removeSubscriptionChange(String subscriptionId) {
    final String url = "/subscriptions/{subscription_id}/change";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Delete the pending subscription change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_subscription_change">remove_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeSubscriptionChange(String subscriptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/change";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * Preview a new subscription change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_subscription_change">preview_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
     * @return A subscription change.
   */
  public SubscriptionChange previewSubscriptionChange(String subscriptionId, SubscriptionChangeCreate body) {
    final String url = "/subscriptions/{subscription_id}/change/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = SubscriptionChange.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Preview a new subscription change
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_subscription_change">preview_subscription_change api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A subscription change.
   */
  public SubscriptionChange previewSubscriptionChange(String subscriptionId, SubscriptionChangeCreate body, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/change/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = SubscriptionChange.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List a subscription's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_invoices">list_subscription_invoices api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A list of the subscription's invoices.
   */
  public Pager<Invoice> listSubscriptionInvoices(String subscriptionId) {
    return listSubscriptionInvoices(subscriptionId, new ListSubscriptionInvoicesParams());
  }

  /**
   * List a subscription's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_invoices">list_subscription_invoices api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link ListSubscriptionInvoicesParams} for this endpoint.
     * @return A list of the subscription's invoices.
   */
  public Pager<Invoice> listSubscriptionInvoices(String subscriptionId, ListSubscriptionInvoicesParams queryParams) {
    final String url = "/subscriptions/{subscription_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new ListSubscriptionInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a subscription's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_invoices">list_subscription_invoices api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link ListSubscriptionInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the subscription's invoices.
   */
  public Pager<Invoice> listSubscriptionInvoices(String subscriptionId, ListSubscriptionInvoicesParams queryParams, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new ListSubscriptionInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a subscription's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_line_items">list_subscription_line_items api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A list of the subscription's line items.
   */
  public Pager<LineItem> listSubscriptionLineItems(String subscriptionId) {
    return listSubscriptionLineItems(subscriptionId, new ListSubscriptionLineItemsParams());
  }

  /**
   * List a subscription's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_line_items">list_subscription_line_items api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link ListSubscriptionLineItemsParams} for this endpoint.
     * @return A list of the subscription's line items.
   */
  public Pager<LineItem> listSubscriptionLineItems(String subscriptionId, ListSubscriptionLineItemsParams queryParams) {
    final String url = "/subscriptions/{subscription_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new ListSubscriptionLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a subscription's line items
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_line_items">list_subscription_line_items api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link ListSubscriptionLineItemsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the subscription's line items.
   */
  public Pager<LineItem> listSubscriptionLineItems(String subscriptionId, ListSubscriptionLineItemsParams queryParams, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/line_items";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new ListSubscriptionLineItemsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, LineItem.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the coupon redemptions for a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_coupon_redemptions">list_subscription_coupon_redemptions api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A list of the the coupon redemptions on a subscription.
   */
  public Pager<CouponRedemption> listSubscriptionCouponRedemptions(String subscriptionId) {
    return listSubscriptionCouponRedemptions(subscriptionId, new ListSubscriptionCouponRedemptionsParams());
  }

  /**
   * List the coupon redemptions for a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_coupon_redemptions">list_subscription_coupon_redemptions api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link ListSubscriptionCouponRedemptionsParams} for this endpoint.
     * @return A list of the the coupon redemptions on a subscription.
   */
  public Pager<CouponRedemption> listSubscriptionCouponRedemptions(String subscriptionId, ListSubscriptionCouponRedemptionsParams queryParams) {
    final String url = "/subscriptions/{subscription_id}/coupon_redemptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new ListSubscriptionCouponRedemptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the coupon redemptions for a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_subscription_coupon_redemptions">list_subscription_coupon_redemptions api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param queryParams The {@link ListSubscriptionCouponRedemptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the coupon redemptions on a subscription.
   */
  public Pager<CouponRedemption> listSubscriptionCouponRedemptions(String subscriptionId, ListSubscriptionCouponRedemptionsParams queryParams, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/coupon_redemptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    if (queryParams == null) queryParams = new ListSubscriptionCouponRedemptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, CouponRedemption.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Show the coupon redemption for a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_subscription_coupon_redemption">get_subscription_coupon_redemption api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return The coupon redemption on a subscription.
   */
  public CouponRedemption getSubscriptionCouponRedemption(String subscriptionId, String couponRedemptionId) {
    final String url = "/subscriptions/{subscription_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Show the coupon redemption for a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_subscription_coupon_redemption">get_subscription_coupon_redemption api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return The coupon redemption on a subscription.
   */
  public CouponRedemption getSubscriptionCouponRedemption(String subscriptionId, String couponRedemptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Delete the coupon redemption from a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_subscription_coupon_redemption">remove_subscription_coupon_redemption api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return Coupon redemption deleted.
   */
  public CouponRedemption removeSubscriptionCouponRedemption(String subscriptionId, String couponRedemptionId) {
    final String url = "/subscriptions/{subscription_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Delete the coupon redemption from a subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_subscription_coupon_redemption">remove_subscription_coupon_redemption api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param couponRedemptionId Coupon Redemption ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return Coupon redemption deleted.
   */
  public CouponRedemption removeSubscriptionCouponRedemption(String subscriptionId, String couponRedemptionId, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/coupon_redemptions/{coupon_redemption_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("coupon_redemption_id", couponRedemptionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = CouponRedemption.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List a subscription add-on's usage records
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_usage">list_usage api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
     * @return A list of the subscription add-on's usage records.
   */
  public Pager<Usage> listUsage(String subscriptionId, String addOnId) {
    return listUsage(subscriptionId, addOnId, new ListUsageParams());
  }

  /**
   * List a subscription add-on's usage records
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_usage">list_usage api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param queryParams The {@link ListUsageParams} for this endpoint.
     * @return A list of the subscription add-on's usage records.
   */
  public Pager<Usage> listUsage(String subscriptionId, String addOnId, ListUsageParams queryParams) {
    final String url = "/subscriptions/{subscription_id}/add_ons/{add_on_id}/usage";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("add_on_id", addOnId);
    if (queryParams == null) queryParams = new ListUsageParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Usage.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a subscription add-on's usage records
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_usage">list_usage api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param queryParams The {@link ListUsageParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the subscription add-on's usage records.
   */
  public Pager<Usage> listUsage(String subscriptionId, String addOnId, ListUsageParams queryParams, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/add_ons/{add_on_id}/usage";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("add_on_id", addOnId);
    if (queryParams == null) queryParams = new ListUsageParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Usage.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Log a usage record on this subscription add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_usage">create_usage api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
     * @return The created usage record.
   */
  public Usage createUsage(String subscriptionId, String addOnId, UsageCreate body) {
    final String url = "/subscriptions/{subscription_id}/add_ons/{add_on_id}/usage";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Usage.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Log a usage record on this subscription add-on
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_usage">create_usage api documentation</a>
   * @param subscriptionId Subscription ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param addOnId Add-on ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-gold`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The created usage record.
   */
  public Usage createUsage(String subscriptionId, String addOnId, UsageCreate body, RequestOptions options) {
    final String url = "/subscriptions/{subscription_id}/add_ons/{add_on_id}/usage";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("subscription_id", subscriptionId);
    urlParams.put("add_on_id", addOnId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Usage.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Get a usage record
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_usage">get_usage api documentation</a>
   * @param usageId Usage Record ID.
     * @return The usage record.
   */
  public Usage getUsage(String usageId) {
    final String url = "/usage/{usage_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("usage_id", usageId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Usage.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Get a usage record
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_usage">get_usage api documentation</a>
   * @param usageId Usage Record ID.
   * @param options The {@link RequestOptions} for this request.
     * @return The usage record.
   */
  public Usage getUsage(String usageId, RequestOptions options) {
    final String url = "/usage/{usage_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("usage_id", usageId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Usage.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update a usage record
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_usage">update_usage api documentation</a>
   * @param usageId Usage Record ID.
   * @param body The body of the request.
     * @return The updated usage record.
   */
  public Usage updateUsage(String usageId, UsageCreate body) {
    final String url = "/usage/{usage_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("usage_id", usageId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Usage.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update a usage record
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_usage">update_usage api documentation</a>
   * @param usageId Usage Record ID.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated usage record.
   */
  public Usage updateUsage(String usageId, UsageCreate body, RequestOptions options) {
    final String url = "/usage/{usage_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("usage_id", usageId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Usage.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Delete a usage record.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_usage">remove_usage api documentation</a>
   * @param usageId Usage Record ID.
   */
  public void removeUsage(String usageId) {
    final String url = "/usage/{usage_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("usage_id", usageId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path);
  }

  /**
   * Delete a usage record.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/remove_usage">remove_usage api documentation</a>
   * @param usageId Usage Record ID.
   * @param options The {@link RequestOptions} for this request.
   */
  public void removeUsage(String usageId, RequestOptions options) {
    final String url = "/usage/{usage_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("usage_id", usageId);
    final String path = this.interpolatePath(url, urlParams);
    this.makeRequest("DELETE", path, options);
  }

  /**
   * List a site's transactions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_transactions">list_transactions api documentation</a>
     * @return A list of the site's transactions.
   */
  public Pager<Transaction> listTransactions() {
    return listTransactions(new ListTransactionsParams());
  }

  /**
   * List a site's transactions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_transactions">list_transactions api documentation</a>
   * @param queryParams The {@link ListTransactionsParams} for this endpoint.
     * @return A list of the site's transactions.
   */
  public Pager<Transaction> listTransactions(ListTransactionsParams queryParams) {
    final String url = "/transactions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListTransactionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Transaction.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a site's transactions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_transactions">list_transactions api documentation</a>
   * @param queryParams The {@link ListTransactionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's transactions.
   */
  public Pager<Transaction> listTransactions(ListTransactionsParams queryParams, RequestOptions options) {
    final String url = "/transactions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListTransactionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Transaction.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a transaction
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_transaction">get_transaction api documentation</a>
   * @param transactionId Transaction ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return A transaction.
   */
  public Transaction getTransaction(String transactionId) {
    final String url = "/transactions/{transaction_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("transaction_id", transactionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a transaction
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_transaction">get_transaction api documentation</a>
   * @param transactionId Transaction ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return A transaction.
   */
  public Transaction getTransaction(String transactionId, RequestOptions options) {
    final String url = "/transactions/{transaction_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("transaction_id", transactionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = Transaction.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Fetch a unique coupon code
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_unique_coupon_code">get_unique_coupon_code api documentation</a>
   * @param uniqueCouponCodeId Unique Coupon Code ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-abc-8dh2-def`.
     * @return A unique coupon code.
   */
  public UniqueCouponCode getUniqueCouponCode(String uniqueCouponCodeId) {
    final String url = "/unique_coupon_codes/{unique_coupon_code_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("unique_coupon_code_id", uniqueCouponCodeId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCode.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a unique coupon code
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_unique_coupon_code">get_unique_coupon_code api documentation</a>
   * @param uniqueCouponCodeId Unique Coupon Code ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-abc-8dh2-def`.
   * @param options The {@link RequestOptions} for this request.
     * @return A unique coupon code.
   */
  public UniqueCouponCode getUniqueCouponCode(String uniqueCouponCodeId, RequestOptions options) {
    final String url = "/unique_coupon_codes/{unique_coupon_code_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("unique_coupon_code_id", uniqueCouponCodeId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCode.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Deactivate a unique coupon code
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_unique_coupon_code">deactivate_unique_coupon_code api documentation</a>
   * @param uniqueCouponCodeId Unique Coupon Code ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-abc-8dh2-def`.
     * @return A unique coupon code.
   */
  public UniqueCouponCode deactivateUniqueCouponCode(String uniqueCouponCodeId) {
    final String url = "/unique_coupon_codes/{unique_coupon_code_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("unique_coupon_code_id", uniqueCouponCodeId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCode.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Deactivate a unique coupon code
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_unique_coupon_code">deactivate_unique_coupon_code api documentation</a>
   * @param uniqueCouponCodeId Unique Coupon Code ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-abc-8dh2-def`.
   * @param options The {@link RequestOptions} for this request.
     * @return A unique coupon code.
   */
  public UniqueCouponCode deactivateUniqueCouponCode(String uniqueCouponCodeId, RequestOptions options) {
    final String url = "/unique_coupon_codes/{unique_coupon_code_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("unique_coupon_code_id", uniqueCouponCodeId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCode.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * Restore a unique coupon code
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_unique_coupon_code">reactivate_unique_coupon_code api documentation</a>
   * @param uniqueCouponCodeId Unique Coupon Code ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-abc-8dh2-def`.
     * @return A unique coupon code.
   */
  public UniqueCouponCode reactivateUniqueCouponCode(String uniqueCouponCodeId) {
    final String url = "/unique_coupon_codes/{unique_coupon_code_id}/restore";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("unique_coupon_code_id", uniqueCouponCodeId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCode.class;
    return this.makeRequest("PUT", path, returnType);
  }

  /**
   * Restore a unique coupon code
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/reactivate_unique_coupon_code">reactivate_unique_coupon_code api documentation</a>
   * @param uniqueCouponCodeId Unique Coupon Code ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-abc-8dh2-def`.
   * @param options The {@link RequestOptions} for this request.
     * @return A unique coupon code.
   */
  public UniqueCouponCode reactivateUniqueCouponCode(String uniqueCouponCodeId, RequestOptions options) {
    final String url = "/unique_coupon_codes/{unique_coupon_code_id}/restore";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("unique_coupon_code_id", uniqueCouponCodeId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = UniqueCouponCode.class;
    return this.makeRequest("PUT", path, options, returnType);
  }

  /**
   * Create a new purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_purchase">create_purchase api documentation</a>
   * @param body The body of the request.
     * @return Returns the new invoices
   */
  public InvoiceCollection createPurchase(PurchaseCreate body) {
    final String url = "/purchases";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_purchase">create_purchase api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the new invoices
   */
  public InvoiceCollection createPurchase(PurchaseCreate body, RequestOptions options) {
    final String url = "/purchases";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Preview a new purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_purchase">preview_purchase api documentation</a>
   * @param body The body of the request.
     * @return Returns preview of the new invoices
   */
  public InvoiceCollection previewPurchase(PurchaseCreate body) {
    final String url = "/purchases/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Preview a new purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_purchase">preview_purchase api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns preview of the new invoices
   */
  public InvoiceCollection previewPurchase(PurchaseCreate body, RequestOptions options) {
    final String url = "/purchases/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Create a pending purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_pending_purchase">create_pending_purchase api documentation</a>
   * @param body The body of the request.
     * @return Returns the pending invoice
   */
  public InvoiceCollection createPendingPurchase(PurchaseCreate body) {
    final String url = "/purchases/pending";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a pending purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_pending_purchase">create_pending_purchase api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the pending invoice
   */
  public InvoiceCollection createPendingPurchase(PurchaseCreate body, RequestOptions options) {
    final String url = "/purchases/pending";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Authorize a purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_authorize_purchase">create_authorize_purchase api documentation</a>
   * @param body The body of the request.
     * @return Returns the authorize invoice
   */
  public InvoiceCollection createAuthorizePurchase(PurchaseCreate body) {
    final String url = "/purchases/authorize";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Authorize a purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_authorize_purchase">create_authorize_purchase api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the authorize invoice
   */
  public InvoiceCollection createAuthorizePurchase(PurchaseCreate body, RequestOptions options) {
    final String url = "/purchases/authorize";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Capture a purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_capture_purchase">create_capture_purchase api documentation</a>
   * @param transactionId Transaction ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return Returns the captured invoice
   */
  public InvoiceCollection createCapturePurchase(String transactionId) {
    final String url = "/purchases/{transaction_id}/capture";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("transaction_id", transactionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, returnType);
  }

  /**
   * Capture a purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_capture_purchase">create_capture_purchase api documentation</a>
   * @param transactionId Transaction ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the captured invoice
   */
  public InvoiceCollection createCapturePurchase(String transactionId, RequestOptions options) {
    final String url = "/purchases/{transaction_id}/capture";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("transaction_id", transactionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, options, returnType);
  }

  /**
   * Cancel Purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/cancelPurchase">cancelPurchase api documentation</a>
   * @param transactionId Transaction ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
     * @return Returns the cancelled invoice
   */
  public InvoiceCollection cancelpurchase(String transactionId) {
    final String url = "/purchases/{transaction_id}/cancel/";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("transaction_id", transactionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, returnType);
  }

  /**
   * Cancel Purchase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/cancelPurchase">cancelPurchase api documentation</a>
   * @param transactionId Transaction ID or UUID. For ID no prefix is used e.g. `e28zov4fw0v2`. For UUID use prefix `uuid-`, e.g. `uuid-123457890`.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the cancelled invoice
   */
  public InvoiceCollection cancelpurchase(String transactionId, RequestOptions options) {
    final String url = "/purchases/{transaction_id}/cancel/";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("transaction_id", transactionId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceCollection.class;
    return this.makeRequest("POST", path, options, returnType);
  }

  /**
   * List the dates that have an available export to download.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_export_dates">get_export_dates api documentation</a>
     * @return Returns a list of dates.
   */
  public ExportDates getExportDates() {
    final String url = "/export_dates";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExportDates.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * List the dates that have an available export to download.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_export_dates">get_export_dates api documentation</a>
   * @param options The {@link RequestOptions} for this request.
     * @return Returns a list of dates.
   */
  public ExportDates getExportDates(RequestOptions options) {
    final String url = "/export_dates";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExportDates.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List of the export files that are available to download.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_export_files">get_export_files api documentation</a>
   * @param exportDate Date for which to get a list of available automated export files. Date must be in YYYY-MM-DD format.
     * @return Returns a list of export files to download.
   */
  public ExportFiles getExportFiles(String exportDate) {
    final String url = "/export_dates/{export_date}/export_files";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("export_date", exportDate);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExportFiles.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * List of the export files that are available to download.
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_export_files">get_export_files api documentation</a>
   * @param exportDate Date for which to get a list of available automated export files. Date must be in YYYY-MM-DD format.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns a list of export files to download.
   */
  public ExportFiles getExportFiles(String exportDate, RequestOptions options) {
    final String url = "/export_dates/{export_date}/export_files";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("export_date", exportDate);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExportFiles.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List the dunning campaigns for a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_dunning_campaigns">list_dunning_campaigns api documentation</a>
     * @return A list of the the dunning_campaigns on an account.
   */
  public Pager<DunningCampaign> listDunningCampaigns() {
    return listDunningCampaigns(new ListDunningCampaignsParams());
  }

  /**
   * List the dunning campaigns for a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_dunning_campaigns">list_dunning_campaigns api documentation</a>
   * @param queryParams The {@link ListDunningCampaignsParams} for this endpoint.
     * @return A list of the the dunning_campaigns on an account.
   */
  public Pager<DunningCampaign> listDunningCampaigns(ListDunningCampaignsParams queryParams) {
    final String url = "/dunning_campaigns";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListDunningCampaignsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, DunningCampaign.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the dunning campaigns for a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_dunning_campaigns">list_dunning_campaigns api documentation</a>
   * @param queryParams The {@link ListDunningCampaignsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the dunning_campaigns on an account.
   */
  public Pager<DunningCampaign> listDunningCampaigns(ListDunningCampaignsParams queryParams, RequestOptions options) {
    final String url = "/dunning_campaigns";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListDunningCampaignsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, DunningCampaign.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Create a new dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_dunning_campaign">create_dunning_campaign api documentation</a>
   * @param body The body of the request.
     * @return A new dunning campaign.
   */
  public DunningCampaign createDunningCampaign(DunningCampaignCreate body) {
    final String url = "/dunning_campaigns";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create a new dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_dunning_campaign">create_dunning_campaign api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A new dunning campaign.
   */
  public DunningCampaign createDunningCampaign(DunningCampaignCreate body, RequestOptions options) {
    final String url = "/dunning_campaigns";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_dunning_campaign">get_dunning_campaign api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return Settings for a dunning campaign.
   */
  public DunningCampaign getDunningCampaign(String dunningCampaignId) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_dunning_campaign">get_dunning_campaign api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for a dunning campaign.
   */
  public DunningCampaign getDunningCampaign(String dunningCampaignId, RequestOptions options) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Update a dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_dunning_campaign">update_dunning_campaign api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return The updated dunning campaign.
   */
  public DunningCampaign updateDunningCampaign(String dunningCampaignId, DunningCampaignUpdate body) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Update a dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/update_dunning_campaign">update_dunning_campaign api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return The updated dunning campaign.
   */
  public DunningCampaign updateDunningCampaign(String dunningCampaignId, DunningCampaignUpdate body, RequestOptions options) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Deactivate a dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_dunning_campaign">deactivate_dunning_campaign api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return The deactivated dunning campaign.
   */
  public DunningCampaign deactivateDunningCampaign(String dunningCampaignId) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("DELETE", path, returnType);
  }

  /**
   * Deactivate a dunning campaign
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/deactivate_dunning_campaign">deactivate_dunning_campaign api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return The deactivated dunning campaign.
   */
  public DunningCampaign deactivateDunningCampaign(String dunningCampaignId, RequestOptions options) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaign.class;
    return this.makeRequest("DELETE", path, options, returnType);
  }

  /**
   * List the custom email templates assignable to a dunning campaign interval
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_dunning_campaign_email_templates">list_dunning_campaign_email_templates api documentation</a>
     * @return A list of the site's assignable custom email templates.
   */
  public Pager<DunningCampaignEmailTemplate> listDunningCampaignEmailTemplates() {
    final String url = "/dunning_campaigns/email_templates";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, DunningCampaignEmailTemplate.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List the custom email templates assignable to a dunning campaign interval
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_dunning_campaign_email_templates">list_dunning_campaign_email_templates api documentation</a>
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the site's assignable custom email templates.
   */
  public Pager<DunningCampaignEmailTemplate> listDunningCampaignEmailTemplates(RequestOptions options) {
    final String url = "/dunning_campaigns/email_templates";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, DunningCampaignEmailTemplate.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * Assign a dunning campaign to multiple plans
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/put_dunning_campaign_bulk_update">put_dunning_campaign_bulk_update api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
     * @return A list of updated plans.
   */
  public DunningCampaignsBulkUpdateResponse putDunningCampaignBulkUpdate(String dunningCampaignId, DunningCampaignsBulkUpdate body) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}/bulk_update";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaignsBulkUpdateResponse.class;
    return this.makeRequest("PUT", path, body, returnType);
  }

  /**
   * Assign a dunning campaign to multiple plans
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/put_dunning_campaign_bulk_update">put_dunning_campaign_bulk_update api documentation</a>
   * @param dunningCampaignId Dunning Campaign ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of updated plans.
   */
  public DunningCampaignsBulkUpdateResponse putDunningCampaignBulkUpdate(String dunningCampaignId, DunningCampaignsBulkUpdate body, RequestOptions options) {
    final String url = "/dunning_campaigns/{dunning_campaign_id}/bulk_update";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("dunning_campaign_id", dunningCampaignId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = DunningCampaignsBulkUpdateResponse.class;
    return this.makeRequest("PUT", path, body, options, returnType);
  }

  /**
   * Show the invoice templates for a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_templates">list_invoice_templates api documentation</a>
     * @return A list of the the invoice templates on a site.
   */
  public Pager<InvoiceTemplate> listInvoiceTemplates() {
    return listInvoiceTemplates(new ListInvoiceTemplatesParams());
  }

  /**
   * Show the invoice templates for a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_templates">list_invoice_templates api documentation</a>
   * @param queryParams The {@link ListInvoiceTemplatesParams} for this endpoint.
     * @return A list of the the invoice templates on a site.
   */
  public Pager<InvoiceTemplate> listInvoiceTemplates(ListInvoiceTemplatesParams queryParams) {
    final String url = "/invoice_templates";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListInvoiceTemplatesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, InvoiceTemplate.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Show the invoice templates for a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_invoice_templates">list_invoice_templates api documentation</a>
   * @param queryParams The {@link ListInvoiceTemplatesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the invoice templates on a site.
   */
  public Pager<InvoiceTemplate> listInvoiceTemplates(ListInvoiceTemplatesParams queryParams, RequestOptions options) {
    final String url = "/invoice_templates";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListInvoiceTemplatesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, InvoiceTemplate.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an invoice template
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_invoice_template">get_invoice_template api documentation</a>
   * @param invoiceTemplateId Invoice template ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return Settings for an invoice template.
   */
  public InvoiceTemplate getInvoiceTemplate(String invoiceTemplateId) {
    final String url = "/invoice_templates/{invoice_template_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_template_id", invoiceTemplateId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceTemplate.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an invoice template
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_invoice_template">get_invoice_template api documentation</a>
   * @param invoiceTemplateId Invoice template ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param options The {@link RequestOptions} for this request.
     * @return Settings for an invoice template.
   */
  public InvoiceTemplate getInvoiceTemplate(String invoiceTemplateId, RequestOptions options) {
    final String url = "/invoice_templates/{invoice_template_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("invoice_template_id", invoiceTemplateId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = InvoiceTemplate.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List the external invoices on a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_invoices">list_external_invoices api documentation</a>
     * @return A list of the the external_invoices on a site.
   */
  public Pager<ExternalInvoice> listExternalInvoices() {
    return listExternalInvoices(new ListExternalInvoicesParams());
  }

  /**
   * List the external invoices on a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_invoices">list_external_invoices api documentation</a>
   * @param queryParams The {@link ListExternalInvoicesParams} for this endpoint.
     * @return A list of the the external_invoices on a site.
   */
  public Pager<ExternalInvoice> listExternalInvoices(ListExternalInvoicesParams queryParams) {
    final String url = "/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListExternalInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalInvoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the external invoices on a site
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_invoices">list_external_invoices api documentation</a>
   * @param queryParams The {@link ListExternalInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_invoices on a site.
   */
  public Pager<ExternalInvoice> listExternalInvoices(ListExternalInvoicesParams queryParams, RequestOptions options) {
    final String url = "/external_invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    if (queryParams == null) queryParams = new ListExternalInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalInvoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an external invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/show_external_invoice">show_external_invoice api documentation</a>
   * @param externalInvoiceId External invoice ID, e.g. `e28zov4fw0v2`.
     * @return Returns the external invoice
   */
  public ExternalInvoice showExternalInvoice(String externalInvoiceId) {
    final String url = "/external_invoices/{external_invoice_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_invoice_id", externalInvoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalInvoice.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an external invoice
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/show_external_invoice">show_external_invoice api documentation</a>
   * @param externalInvoiceId External invoice ID, e.g. `e28zov4fw0v2`.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the external invoice
   */
  public ExternalInvoice showExternalInvoice(String externalInvoiceId, RequestOptions options) {
    final String url = "/external_invoices/{external_invoice_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_invoice_id", externalInvoiceId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalInvoice.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List the external payment phases on an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscription_external_payment_phases">list_external_subscription_external_payment_phases api documentation</a>
   * @param externalSubscriptionId External subscription id
     * @return A list of the the external_payment_phases on a site.
   */
  public Pager<ExternalPaymentPhase> listExternalSubscriptionExternalPaymentPhases(String externalSubscriptionId) {
    return listExternalSubscriptionExternalPaymentPhases(externalSubscriptionId, new ListExternalSubscriptionExternalPaymentPhasesParams());
  }

  /**
   * List the external payment phases on an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscription_external_payment_phases">list_external_subscription_external_payment_phases api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param queryParams The {@link ListExternalSubscriptionExternalPaymentPhasesParams} for this endpoint.
     * @return A list of the the external_payment_phases on a site.
   */
  public Pager<ExternalPaymentPhase> listExternalSubscriptionExternalPaymentPhases(String externalSubscriptionId, ListExternalSubscriptionExternalPaymentPhasesParams queryParams) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_payment_phases";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    if (queryParams == null) queryParams = new ListExternalSubscriptionExternalPaymentPhasesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalPaymentPhase.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List the external payment phases on an external subscription
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_external_subscription_external_payment_phases">list_external_subscription_external_payment_phases api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param queryParams The {@link ListExternalSubscriptionExternalPaymentPhasesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_payment_phases on a site.
   */
  public Pager<ExternalPaymentPhase> listExternalSubscriptionExternalPaymentPhases(String externalSubscriptionId, ListExternalSubscriptionExternalPaymentPhasesParams queryParams, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_payment_phases";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    if (queryParams == null) queryParams = new ListExternalSubscriptionExternalPaymentPhasesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalPaymentPhase.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch an external payment phase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_subscription_external_payment_phase">get_external_subscription_external_payment_phase api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param externalPaymentPhaseId External payment phase ID, e.g. `a34ypb2ef9w1`.
     * @return Details for an external payment phase.
   */
  public ExternalPaymentPhase getExternalSubscriptionExternalPaymentPhase(String externalSubscriptionId, String externalPaymentPhaseId) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_payment_phases/{external_payment_phase_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    urlParams.put("external_payment_phase_id", externalPaymentPhaseId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalPaymentPhase.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch an external payment phase
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_external_subscription_external_payment_phase">get_external_subscription_external_payment_phase api documentation</a>
   * @param externalSubscriptionId External subscription id
   * @param externalPaymentPhaseId External payment phase ID, e.g. `a34ypb2ef9w1`.
   * @param options The {@link RequestOptions} for this request.
     * @return Details for an external payment phase.
   */
  public ExternalPaymentPhase getExternalSubscriptionExternalPaymentPhase(String externalSubscriptionId, String externalPaymentPhaseId, RequestOptions options) {
    final String url = "/external_subscriptions/{external_subscription_id}/external_payment_phases/{external_payment_phase_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("external_subscription_id", externalSubscriptionId);
    urlParams.put("external_payment_phase_id", externalPaymentPhaseId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = ExternalPaymentPhase.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List entitlements granted to an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_entitlements">list_entitlements api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the entitlements granted to an account.
   */
  public Pager<Entitlement> listEntitlements(String accountId) {
    return listEntitlements(accountId, new ListEntitlementsParams());
  }

  /**
   * List entitlements granted to an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_entitlements">list_entitlements api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListEntitlementsParams} for this endpoint.
     * @return A list of the entitlements granted to an account.
   */
  public Pager<Entitlement> listEntitlements(String accountId, ListEntitlementsParams queryParams) {
    final String url = "/accounts/{account_id}/entitlements";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListEntitlementsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Entitlement.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List entitlements granted to an account
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_entitlements">list_entitlements api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListEntitlementsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the entitlements granted to an account.
   */
  public Pager<Entitlement> listEntitlements(String accountId, ListEntitlementsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/entitlements";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListEntitlementsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Entitlement.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's external subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_subscriptions">list_account_external_subscriptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
     * @return A list of the the external_subscriptions on an account.
   */
  public Pager<ExternalSubscription> listAccountExternalSubscriptions(String accountId) {
    return listAccountExternalSubscriptions(accountId, new ListAccountExternalSubscriptionsParams());
  }

  /**
   * List an account's external subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_subscriptions">list_account_external_subscriptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountExternalSubscriptionsParams} for this endpoint.
     * @return A list of the the external_subscriptions on an account.
   */
  public Pager<ExternalSubscription> listAccountExternalSubscriptions(String accountId, ListAccountExternalSubscriptionsParams queryParams) {
    final String url = "/accounts/{account_id}/external_subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountExternalSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalSubscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List an account's external subscriptions
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_account_external_subscriptions">list_account_external_subscriptions api documentation</a>
   * @param accountId Account ID or code. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-bob`.
   * @param queryParams The {@link ListAccountExternalSubscriptionsParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the the external_subscriptions on an account.
   */
  public Pager<ExternalSubscription> listAccountExternalSubscriptions(String accountId, ListAccountExternalSubscriptionsParams queryParams, RequestOptions options) {
    final String url = "/accounts/{account_id}/external_subscriptions";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("account_id", accountId);
    if (queryParams == null) queryParams = new ListAccountExternalSubscriptionsParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, ExternalSubscription.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * Fetch a business entity
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_business_entity">get_business_entity api documentation</a>
   * @param businessEntityId Business Entity ID. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-entity1`.
     * @return Business entity details
   */
  public BusinessEntity getBusinessEntity(String businessEntityId) {
    final String url = "/business_entities/{business_entity_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("business_entity_id", businessEntityId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BusinessEntity.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a business entity
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_business_entity">get_business_entity api documentation</a>
   * @param businessEntityId Business Entity ID. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-entity1`.
   * @param options The {@link RequestOptions} for this request.
     * @return Business entity details
   */
  public BusinessEntity getBusinessEntity(String businessEntityId, RequestOptions options) {
    final String url = "/business_entities/{business_entity_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("business_entity_id", businessEntityId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = BusinessEntity.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * List business entities
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_business_entities">list_business_entities api documentation</a>
     * @return List of all business entities on your site.
   */
  public Pager<BusinessEntity> listBusinessEntities() {
    final String url = "/business_entities";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, BusinessEntity.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List business entities
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_business_entities">list_business_entities api documentation</a>
   * @param options The {@link RequestOptions} for this request.
     * @return List of all business entities on your site.
   */
  public Pager<BusinessEntity> listBusinessEntities(RequestOptions options) {
    final String url = "/business_entities";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, BusinessEntity.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List gift cards
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_gift_cards">list_gift_cards api documentation</a>
     * @return List of all created gift cards on your site.
   */
  public Pager<GiftCard> listGiftCards() {
    final String url = "/gift_cards";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, GiftCard.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * List gift cards
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_gift_cards">list_gift_cards api documentation</a>
   * @param options The {@link RequestOptions} for this request.
     * @return List of all created gift cards on your site.
   */
  public Pager<GiftCard> listGiftCards(RequestOptions options) {
    final String url = "/gift_cards";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, GiftCard.class).getType();
    return new Pager<>(path, null, this, parameterizedType);
  }

  /**
   * Create gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_gift_card">create_gift_card api documentation</a>
   * @param body The body of the request.
     * @return Returns the gift card
   */
  public GiftCard createGiftCard(GiftCardCreate body) {
    final String url = "/gift_cards";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Create gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/create_gift_card">create_gift_card api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the gift card
   */
  public GiftCard createGiftCard(GiftCardCreate body, RequestOptions options) {
    final String url = "/gift_cards";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Fetch a gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_gift_card">get_gift_card api documentation</a>
   * @param giftCardId Gift Card ID, e.g. `e28zov4fw0v2`.
     * @return Gift card details
   */
  public GiftCard getGiftCard(String giftCardId) {
    final String url = "/gift_cards/{gift_card_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("gift_card_id", giftCardId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("GET", path, returnType);
  }

  /**
   * Fetch a gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/get_gift_card">get_gift_card api documentation</a>
   * @param giftCardId Gift Card ID, e.g. `e28zov4fw0v2`.
   * @param options The {@link RequestOptions} for this request.
     * @return Gift card details
   */
  public GiftCard getGiftCard(String giftCardId, RequestOptions options) {
    final String url = "/gift_cards/{gift_card_id}";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("gift_card_id", giftCardId);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("GET", path, options, returnType);
  }

  /**
   * Preview gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_gift_card">preview_gift_card api documentation</a>
   * @param body The body of the request.
     * @return Returns the gift card
   */
  public GiftCard previewGiftCard(GiftCardCreate body) {
    final String url = "/gift_cards/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Preview gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/preview_gift_card">preview_gift_card api documentation</a>
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Returns the gift card
   */
  public GiftCard previewGiftCard(GiftCardCreate body, RequestOptions options) {
    final String url = "/gift_cards/preview";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * Redeem gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/redeem_gift_card">redeem_gift_card api documentation</a>
   * @param redemptionCode Gift Card redemption code, e.g., `N1A2T8IRXSCMO40V`.
   * @param body The body of the request.
     * @return Redeems and returns the gift card
   */
  public GiftCard redeemGiftCard(String redemptionCode, GiftCardRedeem body) {
    final String url = "/gift_cards/{redemption_code}/redeem";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("redemption_code", redemptionCode);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("POST", path, body, returnType);
  }

  /**
   * Redeem gift card
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/redeem_gift_card">redeem_gift_card api documentation</a>
   * @param redemptionCode Gift Card redemption code, e.g., `N1A2T8IRXSCMO40V`.
   * @param body The body of the request.
   * @param options The {@link RequestOptions} for this request.
     * @return Redeems and returns the gift card
   */
  public GiftCard redeemGiftCard(String redemptionCode, GiftCardRedeem body, RequestOptions options) {
    final String url = "/gift_cards/{redemption_code}/redeem";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("redemption_code", redemptionCode);
    final String path = this.interpolatePath(url, urlParams);
    Type returnType = GiftCard.class;
    return this.makeRequest("POST", path, body, options, returnType);
  }

  /**
   * List a business entity's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_business_entity_invoices">list_business_entity_invoices api documentation</a>
   * @param businessEntityId Business Entity ID. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-entity1`.
     * @return A list of the business entity's invoices.
   */
  public Pager<Invoice> listBusinessEntityInvoices(String businessEntityId) {
    return listBusinessEntityInvoices(businessEntityId, new ListBusinessEntityInvoicesParams());
  }

  /**
   * List a business entity's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_business_entity_invoices">list_business_entity_invoices api documentation</a>
   * @param businessEntityId Business Entity ID. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-entity1`.
   * @param queryParams The {@link ListBusinessEntityInvoicesParams} for this endpoint.
     * @return A list of the business entity's invoices.
   */
  public Pager<Invoice> listBusinessEntityInvoices(String businessEntityId, ListBusinessEntityInvoicesParams queryParams) {
    final String url = "/business_entities/{business_entity_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("business_entity_id", businessEntityId);
    if (queryParams == null) queryParams = new ListBusinessEntityInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }

  /**
   * List a business entity's invoices
   *
   * @see <a href="https://developers.recurly.com/api/v2021-02-25#operation/list_business_entity_invoices">list_business_entity_invoices api documentation</a>
   * @param businessEntityId Business Entity ID. For ID no prefix is used e.g. `e28zov4fw0v2`. For code use prefix `code-`, e.g. `code-entity1`.
   * @param queryParams The {@link ListBusinessEntityInvoicesParams} for this endpoint.
   * @param options The {@link RequestOptions} for this request.
     * @return A list of the business entity's invoices.
   */
  public Pager<Invoice> listBusinessEntityInvoices(String businessEntityId, ListBusinessEntityInvoicesParams queryParams, RequestOptions options) {
    final String url = "/business_entities/{business_entity_id}/invoices";
    final HashMap<String, String> urlParams = new HashMap<String, String>();
    urlParams.put("business_entity_id", businessEntityId);
    if (queryParams == null) queryParams = new ListBusinessEntityInvoicesParams();
    final HashMap<String, Object> paramsMap = queryParams.getParams();
    final String path = this.interpolatePath(url, urlParams);
    Type parameterizedType = TypeToken.getParameterized(Pager.class, Invoice.class).getType();
    return new Pager<>(path, paramsMap, this, parameterizedType);
  }
}

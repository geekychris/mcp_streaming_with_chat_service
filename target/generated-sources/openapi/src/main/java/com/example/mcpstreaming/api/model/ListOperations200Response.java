package com.example.mcpstreaming.api.model;

import java.net.URI;
import java.util.Objects;
import com.example.mcpstreaming.api.model.OperationInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.HashMap;
import java.util.Map;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ListOperations200Response
 */

@JsonTypeName("listOperations_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-05T06:37:48.904618341Z[Etc/UTC]")
public class ListOperations200Response {

  @Valid
  private Map<String, OperationInfo> operations = new HashMap<>();

  public ListOperations200Response operations(Map<String, OperationInfo> operations) {
    this.operations = operations;
    return this;
  }

  public ListOperations200Response putOperationsItem(String key, OperationInfo operationsItem) {
    if (this.operations == null) {
      this.operations = new HashMap<>();
    }
    this.operations.put(key, operationsItem);
    return this;
  }

  /**
   * Get operations
   * @return operations
  */
  @Valid 
  @Schema(name = "operations", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("operations")
  public Map<String, OperationInfo> getOperations() {
    return operations;
  }

  public void setOperations(Map<String, OperationInfo> operations) {
    this.operations = operations;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ListOperations200Response listOperations200Response = (ListOperations200Response) o;
    return Objects.equals(this.operations, listOperations200Response.operations);
  }

  @Override
  public int hashCode() {
    return Objects.hash(operations);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ListOperations200Response {\n");
    sb.append("    operations: ").append(toIndentedString(operations)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}


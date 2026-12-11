
import pytest

from src.employee_etl import transform_data, validate_data


def test_annual_salary_calculation():

    employees = [
        {
            "employee_id": "101",
            "name": "Amit",
            "monthly_salary": "50000"
        }
    ]

    result = transform_data(employees)

    assert result[0]["annual_salary"] == 600000


def test_valid_employee_records():

    employees = [
        {
            "employee_id": "101",
            "name": "Amit",
            "monthly_salary": "50000"
        }
    ]

    assert validate_data(employees) is True


def test_duplicate_employee_ids():

    employees = [
        {
            "employee_id": "101",
            "name": "Amit",
            "monthly_salary": "50000"
        },
        {
            "employee_id": "101",
            "name": "Rahul",
            "monthly_salary": "40000"
        }
    ]

    with pytest.raises(ValueError):
        validate_data(employees)

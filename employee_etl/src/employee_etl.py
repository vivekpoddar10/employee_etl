import csv
import os
import sys

# read data from csv
def extract_data(file_path):
    with open(file_path, 'r', newline='') as file:
        reader = csv.DictReader(file)
        return list(reader)

def transform_data(employees:list[dict])->list[dict]:
    for employee in employees:
        employee["annual_salary"] = (
            float(employee["monthly_salary"]) * 12
        )
    return employees

def validate_data(employees:list[dict])->bool:
    employee_ids = [employee['employee_id'] for employee in employees]

    # check duplicate employee records
    if len(employees) != len(set(employee_ids)):
        raise ValueError('Duplicate Employee Id found')

    for employee in employees:
        if not employee['name']:
            raise ValueError("Employee name can't ne empty")
        if float(employee['monthly_salary']) <= 0:
            raise ValueError("Invalid salary")

    return True

def main():
    file_path = os.path.join(
        os.path.dirname(__file__),
        "..",
        "data",
        "employees.csv"
    )

    try:
        employees = extract_data(file_path)
        employees = transform_data(employees)
        validate_data(employees)
    except Exception as err:
        print(f'Pipeline failed due to {err}')
        sys.exit(1)
    else:
        print(f'Record processed: {len(employees)}')

        for employee in employees:
            print(employee['name'], employee["annual_salary"])

        print("ETL completed")


if __name__ == "__main__":
    main()

